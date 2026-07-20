package com.demo.lab.base;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BasedError<T> {

    // Request Entity Too Large, Bad Request, ...
    // 7003
    private String code;

    // Detail error for user
    private T description;

}
