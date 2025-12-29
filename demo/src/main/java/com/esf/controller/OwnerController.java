package com.esf.controller;

import com.esf.entity.Owner;
import com.esf.mapper.OwnerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/owner") // 设置公共前缀，访问路径都是 /owner/...
public class OwnerController {

    @Autowired
    private OwnerMapper ownerMapper;

    /**
     * 1. 房东列表页
     * URL: http://localhost:8080/owner/list
     */
    @GetMapping("/list")
    public String list(Model model) {
        List<Owner> owners = ownerMapper.findAll();
        model.addAttribute("owners", owners);
        return "owner_list"; // 需要新建 owner_list.html
    }

    /**
     * 2. 显示“新增房东”表单
     * URL: http://localhost:8080/owner/add
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // 传入一个空对象，方便前端表单绑定
        model.addAttribute("owner", new Owner());
        return "owner_form"; // 需要新建 owner_form.html
    }

    /**
     * 3. 显示“编辑房东”表单
     * URL: http://localhost:8080/owner/edit/{id}
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        // 先去数据库查出旧数据
        Owner owner = ownerMapper.findById(id);
        model.addAttribute("owner", owner);
        return "owner_form"; // 复用同一个表单页面
    }

    /**
     * 4. 处理提交（新增 或 修改）
     * URL: POST /owner/save
     */
    @PostMapping("/save")
    public String save(Owner owner) {
        // 判断 ID 是否为空：为空是新增，不为空是修改
        if (owner.getOwnerId() == null) {
            ownerMapper.insert(owner);
        } else {
            ownerMapper.update(owner);
        }
        // 保存完成后，重定向回列表页
        return "redirect:/owner/list";
    }

    /**
     * 5. 删除房东
     * URL: http://localhost:8080/owner/delete/{id}
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        try {
            ownerMapper.deleteById(id);
        } catch (Exception e) {
            // 注意：如果该房东名下有房子，数据库会因为外键约束报错，无法删除。
            // 简单处理：这里打印错误，实际项目中应该给前端提示
            System.out.println("删除失败：该房东名下可能还有房源。");
        }
        return "redirect:/owner/list";
    }
}