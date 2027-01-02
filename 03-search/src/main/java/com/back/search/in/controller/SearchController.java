package com.back.search.in.controller;

import com.back.search.app.facade.SearchPostFacade;
import com.back.search.app.usecase.SearchPostCondition;
import com.back.search.domain.SearchPost;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchController {
    private final SearchPostFacade searchPostFacade;

    @GetMapping
    public Page<SearchPost> search(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @Valid SearchPostCondition condition
    ) {
        return searchPostFacade.search(condition, PageRequest.of(page, size));
    }
}
