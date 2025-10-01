package co.com.pragma.mapper.mappers;

import co.com.pragma.errors.utils.ResponseMessage;
import co.com.pragma.mapper.dto.Response;

public class ResponseMapper {

    public static <T, E extends ResponseMessage> Response<T> mapBodyResponse(E responseCode, T data){
        return  new Response<>(responseCode.getMessage(), responseCode.getBusinessCode(), data);
    }

}
