package com.portfolio.scm.service;

import com.portfolio.scm.model.*;
import java.util.Comparator;
import java.util.List;

public class SelectionServices {
   public Quote chooseBestQuote(List<Quote> quotes){
List<Quote> valid = quotes.stream()
.filter(Quote:: meetsAllSpecs)
.collect(java.util.stream.Collectors.toList());

if (valid.isEmpty()){
    throw new IllegalStateException("No valid quotes available");
   } 
   return valid.stream()
    .min(Comparator
        .comparingLong(Quote:: totalCostCents)
        .thenComparingInt(Quote:: getLeadDays))
    .orElseThrow(() -> new IllegalStateException("No quotes available"));
         
   }

}
