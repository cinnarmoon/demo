package com.esf.controller;

import com.esf.entity.House;
import com.esf.entity.HouseType;
import com.esf.entity.Owner;
import com.esf.mapper.HouseMapper;
import com.esf.mapper.HouseTypeMapper;
import com.esf.mapper.OwnerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/house") // 统一前缀
public class HouseController {

    @Autowired
    private HouseMapper houseMapper;

    @Autowired
    private OwnerMapper ownerMapper;     // 需要用来获取房东列表

    @Autowired
    private HouseTypeMapper houseTypeMapper; // 需要用来获取户型列表

    /**
     * 1. 房源列表页 (支持搜索)
     * URL: /house/list?keyword=xxx
     */
    @GetMapping("/list")
    public String listHouses(@RequestParam(value = "keyword", required = false) String keyword,
                             Model model) {

        List<Map<String, Object>> houses;

        if (keyword != null && !keyword.trim().isEmpty()) {
            // 如果有搜索词 -> 调用模糊查询
            houses = houseMapper.findHousesByKeyword(keyword);
        } else {
            // 如果没搜索词 -> 查所有 (保持原有逻辑)
            houses = houseMapper.findAllHouses();
        }

        model.addAttribute("houses", houses);
        // 把搜索词传回前端，让输入框里还能显示刚才搜的词，体验更好
        model.addAttribute("keyword", keyword);

        return "house_list";
    }

    /**
     * 2. 显示“新增房源”表单
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // 1. 准备空对象
        model.addAttribute("house", new House());

        // 2. 准备下拉框数据 (所有房东 + 所有户型)
        List<Owner> owners = ownerMapper.findAll();
        List<HouseType> types = houseTypeMapper.findAll();

        model.addAttribute("owners", owners);
        model.addAttribute("types", types);

        return "house_form"; // 需要新建 house_form.html
    }

    /**
     * 3. 显示“编辑房源”表单
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        // 1. 查出旧房源
        House house = houseMapper.findById(id);
        model.addAttribute("house", house);

        // 2. 准备下拉框数据
        model.addAttribute("owners", ownerMapper.findAll());
        model.addAttribute("types", houseTypeMapper.findAll());

        return "house_form"; // 复用表单
    }

    /**
     * 4. 保存房源 (新增或修改)
     */
    @PostMapping("/save")
    public String save(House house) {
        if (house.getHouseId() == null) {
            // ID为空 -> 新增
            // 默认状态设为 "未租" (虽然数据库有默认值，但显式设置更安全)
            if (house.getStatus() == null) {
                house.setStatus("未租");
            }
            houseMapper.insert(house);
        } else {
            // ID不为空 -> 修改
            houseMapper.update(house);
        }
        return "redirect:/house/list";
    }

    /**
     * 5. 删除房源
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        try {
            houseMapper.deleteById(id);
        } catch (Exception e) {
            System.out.println("删除失败，该房源可能有租赁记录或外键约束");
        }
        return "redirect:/house/list";
    }
}