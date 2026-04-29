package com.back.global;


import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Rq {
    private final String actionName;
    private final Map<String, String> params;

    public Rq(String cmd)
    {
        String[] cmdToken = cmd.split("\\?",2);
        actionName = cmdToken[0].trim();

        String queryString = cmdToken.length == 2 ? cmdToken[1].trim() : "";

        params = Arrays
                .stream(queryString.split("&")) // chaining
                .map(e->e.split("=", 2)) // chaining
                .filter(e->e.length == 2 && !e[0].isBlank() && !e[1].isBlank()) //chaining
                .collect(Collectors.toMap(e-> e[0].trim(), e->e[1].trim())); // end point oper
    }

    public int getParamAsInt(String actionName, int defaultValue) {
        String param = getParam(actionName, "");
        if(param.isBlank())return defaultValue;
        try{
            return Integer.parseInt(param);
        }
        catch(NumberFormatException e) {
            return defaultValue;
        }
    }

    public String getParam(String actionName, String defaultValue) {
        return params.getOrDefault(actionName, defaultValue);
    }

    public String getActionName(){return actionName;}
}
