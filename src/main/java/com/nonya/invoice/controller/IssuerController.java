package com.nonya.invoice.controller;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.entity.Issuer;
import com.nonya.invoice.mapper.IssuerMapper;
import com.nonya.invoice.service.IssuerService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequestMapping("/issuer")
@RestController
@Slf4j
@Api("issuer")
public class IssuerController {
    private final IssuerService issuerService;

    public IssuerController(IssuerService issuerService) {
        this.issuerService = issuerService;
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody @Validated IssuerDto issuerDto) {
        issuerService.save(issuerDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssuerDto> findById(@PathVariable("id") Long id) {
        IssuerDto issuer = issuerService.findById(id);
        return ResponseEntity.ok(issuer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        Optional.ofNullable(issuerService.findById(id)).orElseThrow(() -> {
            log.error("Unable to delete non-existent data！");
            return new ResourceNotFoundException();
        });
        issuerService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page-query")
    public ResponseEntity<Page<IssuerDto>> pageQuery(IssuerDto issuerDto, @PageableDefault(sort = "createAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<IssuerDto> issuerPage = issuerService.findByCondition(issuerDto, pageable);
        return ResponseEntity.ok(issuerPage);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@RequestBody @Validated IssuerDto issuerDto, @PathVariable("id") Long id) {
        issuerService.update(issuerDto, id);
        return ResponseEntity.ok().build();
    }
}