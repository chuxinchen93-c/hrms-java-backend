package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.entity.Training;
import com.ccx58.hrsys_ssm.service.TrainingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("train")
@Tag(name = "Training Controller", description = "培训发展接口")
public class TrainingController {

    @Autowired
    TrainingService trainingService;

    @Operation(summary = "search training", description = "根据条件查询培训记录")
    @GetMapping
    public List<Training> search(Training condition) {
        return trainingService.search(condition);
    }

    @Operation(summary = "search training by id", description = "根据ID查询培训记录")
    @GetMapping("{id}")
    public Training search(@Parameter(description = "培训id", name = "id", required = true) @PathVariable Integer id) {
        return trainingService.searchById(id);
    }

    @Operation(summary = "add training", description = "新增培训记录")
    @PostMapping
    public boolean add(@RequestBody Training training) {
        return trainingService.add(training);
    }

    @Operation(summary = "update training", description = "修改培训记录")
    @PutMapping
    public boolean update(@RequestBody Training training) {
        return trainingService.update(training);
    }

    @Operation(summary = "delete training", description = "删除培训记录")
    @DeleteMapping("{id}")
    public boolean delete(@Parameter(description = "培训id", name = "id", required = true) @PathVariable Integer id) {
        return trainingService.delete(id);
    }
}
