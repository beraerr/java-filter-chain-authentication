package com.vizja.sw.lab5;

import com.vizja.sw.lab5.lib.BaseController;
import com.vizja.sw.lab5.lib.http.HttpRequest;
import com.vizja.sw.lab5.lib.http.HttpResponse;

public class TestController extends BaseController {

    @Override
    public void doGet(HttpRequest request, HttpResponse response) {
        response.getWriter().println("OK");
    }
}

