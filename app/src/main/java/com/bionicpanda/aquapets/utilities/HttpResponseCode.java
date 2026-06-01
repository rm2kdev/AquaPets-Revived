package com.bionicpanda.aquapets.utilities;

/** HTTP status constants (formerly twitter4j.internal.http.HttpResponseCode). */
public interface HttpResponseCode {
    int BAD_GATEWAY = 502;
    int BAD_REQUEST = 400;
    int ENHANCE_YOUR_CLAIM = 420;
    int FORBIDDEN = 403;
    int FOUND = 302;
    int GATEWAY_TIMEOUT = 504;
    int INTERNAL_SERVER_ERROR = 500;
    int MULTIPLE_CHOICES = 300;
    int NOT_ACCEPTABLE = 406;
    int NOT_FOUND = 404;
    int NOT_MODIFIED = 304;
    int OK = 200;
    int SERVICE_UNAVAILABLE = 503;
    int TOO_MANY_REQUESTS = 429;
    int UNAUTHORIZED = 401;
    int UNPROCESSABLE_ENTITY = 422;
}
