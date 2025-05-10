package edu.fvtc.tictactoe;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class RestClient {

    private static final String TAG = "RestClient";

    public static void executeGetRequest(String url,
                                         Context context,
                                         VolleyCallback volleyCallback)
    {
        Log.d(TAG, "executeGetRequest: Start");
        RequestQueue queue = Volley.newRequestQueue(context);
        ArrayList<Game> games = new ArrayList<Game>();
        Log.d(TAG, "executeGetRequest: " + url);

        try{
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                    new Response.Listener<String>() {
                        @RequiresApi(api = Build.VERSION_CODES.O)
                        @Override
                        public void onResponse(String response) {
                            Log.d(TAG, "onResponse: " + response);

                            // Process the json into ArrayList<Game>
                            try{
                                JSONArray items = new JSONArray(response);

                                for(int i = 0; i < items.length(); i++){
                                    JSONObject object = items.getJSONObject(i);
                                    Game game = new Game();
                                    game.setId(UUID.fromString(object.getString("id")));
                                    game.setConnectionId(object.getString("connectionId"));
                                    game.setPlayer1(object.getString("player1"));
                                    game.setGameState(object.getString("gameState"));
                                    game.setPlayer2(object.getString("player2"));
                                    game.setWinner(object.getString("winner"));
                                    game.setCompleted(object.getBoolean("completed"));

                                    String date = object.getString("lastUpdateDate");
                                    LocalDateTime localdatetime = LocalDateTime.parse(date);
                                    game.setLastUpdateDate(localdatetime);

                                    games.add(game);

                                }
                                Log.d(TAG, "onResponse: " + games.size());
                                volleyCallback.onSuccess(games);
                            }
                            catch(JSONException e)
                            {
                                Log.d(TAG, "onResponse: " + e.getMessage());
                            }


                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.d(TAG, "onErrorResponse: " + error.getMessage());
                        }
                    });

            // THE MOST IMPORTANT HERE.
            Log.d(TAG, "executeGetRequest: Add to queue");
            queue.add(stringRequest);
        }
        catch(Exception e)
        {
            Log.d(TAG, "executeGetRequest: " + e.getMessage());
        }
    }
    public static void executeGetOneRequest(String url,
                                            Context context,
                                            VolleyCallback volleyCallback)



    {
        Log.d(TAG, "executeGetOneRequest: Start");
        RequestQueue queue = Volley.newRequestQueue(context);
        ArrayList<Game> games = new ArrayList<Game>();
        Log.d(TAG, "executeGetOneRequest: " + url);

        try{
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                    new Response.Listener<String>() {
                        @RequiresApi(api = Build.VERSION_CODES.O)
                        @Override
                        public void onResponse(String response) {
                            Log.d(TAG, "onResponse : " + response);

                            // Process the json into ArrayList<Game>
                            try{

                                JSONObject object =  new JSONObject(response);
                                Game game = new Game();
                                game.setId(UUID.fromString(object.getString("id")));
                                game.setConnectionId(object.getString("connectionId"));
                                game.setPlayer1(object.getString("player1"));
                                game.setGameState(object.getString("gameState"));
                                game.setPlayer2(object.getString("player2"));
                                game.setWinner(object.getString("winner"));
                                game.setCompleted(object.getBoolean("completed"));
                                game.setLastUpdateDate(LocalDateTime.parse(object.getString("lastUpdateDate")));

                                games.add(game);

                                volleyCallback.onSuccess(games);
                            }
                            catch(JSONException e)
                            {
                                Log.d(TAG, "onResponse: Error: " + e.getMessage());
                            }


                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.d(TAG, "onErrorResponse: " + error.getMessage());
                        }
                    });

            // THE MOST IMPORTANT HERE.
            queue.add(stringRequest);
        }
        catch(Exception e)
        {
            Log.d(TAG, "executeGetOneRequest: " + e.getMessage());
        }
    }

    public static void executePostRequest(Game game,
                                          String url,
                                          Context context,
                                          VolleyCallback volleyCallback)
    {
        try{

            executeRequest(game, url, context, volleyCallback, Request.Method.POST);
        }
        catch(Exception e)
        {
            Log.d(TAG, "executePostRequest: Error: " + e.getMessage());
        }


    }

    public static void executeDeleteRequest(Game game,
                                            String url,
                                            Context context,
                                            VolleyCallback volleyCallback)
    {
        try{
            executeRequest(game, url, context, volleyCallback, Request.Method.DELETE);
        }
        catch(Exception e)
        {
            Log.d(TAG, "executePostRequest: Error: " + e.getMessage());
        }


    }

    public static void executePutRequest(Game game,
                                         String url,
                                         Context context,
                                         VolleyCallback volleyCallback)
    {
        try{
            executeRequest(game, url, context, volleyCallback, Request.Method.PUT);
        }
        catch(Exception e)
        {
            Log.d(TAG, "executePostRequest: Error: " + e.getMessage());
        }


    }


    private static void executeRequest(Game game,
                                       String url,
                                       Context context,
                                       VolleyCallback volleyCallback,
                                       int method) {

        Log.d(TAG, "executeRequest: " + method + " : " + url);

        try{
            RequestQueue queue  = Volley.newRequestQueue(context);

            JSONObject jsonObject = new JSONObject();

            jsonObject.put("id", game.getId());
            jsonObject.put("connectionid", game.getConnectionId());
            jsonObject.put("player1", game.getPlayer1());
            jsonObject.put("player2", game.getPlayer2());
            jsonObject.put("winner", game.getWinner());
            jsonObject.put("completed", game.getCompleted());
            jsonObject.put("gamestate", game.getGameState());
            jsonObject.put("lastupdatedate", game.getLastUpdateDate());

            final String requestBody = jsonObject.toString();
            Log.d(TAG, "executeRequest: " + requestBody);

            JsonObjectRequest request = new JsonObjectRequest(method, url, jsonObject,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {

                            try {
                                Log.d(TAG, "Success Response: " + response);
                                game.setId(UUID.fromString(response.getString("id")));
                                ArrayList<Game> games = new ArrayList<>();
                                games.add(game);
                                volleyCallback.onSuccess(games);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.d(TAG, "onErrorResponse: " + error.getMessage());
                        }
                    })
            {
                @Override
                public byte[] getBody(){
                    Log.i(TAG, "getBody: " + jsonObject.toString());
                    return jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                }
            };

            queue.add(request);

        }
        catch(Exception e)
        {
            Log.d(TAG, "executeRequest: Error" + e.getMessage());
        }

    }
}

