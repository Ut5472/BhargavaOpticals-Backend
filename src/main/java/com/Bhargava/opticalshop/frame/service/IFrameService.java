package com.bhargava.opticalshop.frame.service;

import java.util.List;

public interface IFrameService {
    List<String> getSuggestions(String field,String query,String brand,String frameType,String modelNumber,String series,String colour);
}
