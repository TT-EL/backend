package com.tongyin.interfaces.rest.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tongyin.application.article.dto.*;
import com.tongyin.application.article.service.ArticleApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/articles")
@Tag(name = "资讯管理", description = "资讯查看、创建、更新、删除等接口")
public class ArticleController {

    private final ArticleApplicationService articleApplicationService;

    public ArticleController(ArticleApplicationService articleApplicationService) {
        this.articleApplicationService = articleApplicationService;
    }

    @GetMapping
    @Operation(summary = "查询资讯列表", description = "分页查询资讯列表，支持按标题、来源、分类筛选")
    public ResponseEntity<Result<Page<ArticleResponse>>> query(@ModelAttribute ArticleQueryRequest request) {
        Page<ArticleResponse> result = articleApplicationService.query(request);
        return ResponseEntity.ok(Result.success(result));
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取资讯详情", description = "根据ID获取资讯详细信息")
    public ResponseEntity<Result<ArticleResponse>> findById(@PathVariable Long id) {
        ArticleResponse response = articleApplicationService.findById(id);
        return ResponseEntity.ok(Result.success(response));
    }

    @PostMapping
    @Operation(summary = "创建资讯", description = "创建新的资讯文章")
    public ResponseEntity<Result<ArticleResponse>> create(@Valid @RequestBody CreateArticleRequest request) {
        ArticleResponse response = articleApplicationService.create(request);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新资讯", description = "更新资讯文章内容")
    public ResponseEntity<Result<ArticleResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateArticleRequest request) {
        ArticleResponse response = articleApplicationService.update(id, request);
        return ResponseEntity.ok(Result.success(response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除资讯", description = "删除指定资讯文章")
    public ResponseEntity<Result<Void>> delete(@PathVariable Long id) {
        articleApplicationService.delete(id);
        return ResponseEntity.ok(Result.success());
    }
}