package org.example.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public record ExchangeResponse(
        String result,
        String documentation,
        String terms_of_use,
        long time_last_update_unix,
        long time_next_update_unix,
        String base_code,

        @SerializedName("conversion_rates")
        Map<String, Double> rates

) {}