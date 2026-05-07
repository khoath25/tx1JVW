package com.coffeeclub.demo;

import com.coffeeclub.demo.entity.MonAn;
import com.coffeeclub.demo.repository.MonAnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class Layout1Controller {

    @Autowired
    private MonAnRepository monAnRepository;
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Trang chủ");
        model.addAttribute("title", "Chào mừng đến với WebShop");
        model.addAttribute("subject", "Đây là trang chủ hiển thị đầy đủ header, sidebar và footer.");
        model.addAttribute("contentTemplate", "pages/home");

        // Sửa từ "content" thành "home" để khớp với file home.html
        model.addAttribute("contentFragment", "home");
        return "layout";
    }

    @GetMapping("/pages/list")
    public String list(Model model) {
        model.addAttribute("pageTitle", "Danh sách món");
        model.addAttribute("contentTemplate", "pages/list");
        model.addAttribute("contentFragment", "list");

        // Lấy toàn bộ danh sách món ăn từ CSDL và gửi sang giao diện
        model.addAttribute("dsMonAn", monAnRepository.findAll());

        return "layout";
    }


    @GetMapping("/pages/update/{id}")
    public String showUpdateForm(@PathVariable("id") String id, Model model) {
        // Tìm món ăn theo mã (ID) trong CSDL
        MonAn monAn = monAnRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mã món không tồn tại:" + id));

        model.addAttribute("monAn", monAn);
        model.addAttribute("pageTitle", "Cập nhật món ăn");
        model.addAttribute("contentTemplate", "pages/update");
        model.addAttribute("contentFragment", "update");
        return "layout";
    }

    // 2. Hàm xử lý lưu dữ liệu sau khi người dùng sửa xong
    @PostMapping("/pages/update")
    public String updateMonAn(@ModelAttribute("monAn") MonAn monAn) {
        // monAnRepository.save() sẽ tự động kiểm tra:
        // Nếu ID đã tồn tại nó sẽ Ghi đè (Update), nếu chưa có nó mới Thêm mới (Create)
        monAnRepository.save(monAn);
        return "redirect:/pages/list";
    }
    @GetMapping("/pages/delete/{id}")
    public String showDeletePage(@PathVariable("id") String maMon, Model model) {
        model.addAttribute("pageTitle", "Xác nhận xóa");
        model.addAttribute("contentTemplate", "pages/delete");
        model.addAttribute("contentFragment", "delete");

        // Tìm món ăn đang cần xóa để hiển thị tên và mã ra màn hình cảnh báo
        MonAn monAn = monAnRepository.findById(maMon)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã món: " + maMon));
        model.addAttribute("monAn", monAn);

        return "layout";
    }

    // 2. Hàm thực thi lệnh XÓA dưới Database
    @PostMapping("/pages/delete/{id}")
    public String deleteMonAn(@PathVariable("id") String maMon) {
        // JPA tự động cung cấp hàm deleteById() cực kỳ tiện lợi
        monAnRepository.deleteById(maMon);

        // Xóa xong thì quay về trang danh sách
        return "redirect:/pages/list";
    }
    @GetMapping("/pages/bootstrap")
    public String bootstrap(Model model) {
        model.addAttribute("pageTitle", "Bootstrap");
        model.addAttribute("contentTemplate", "pages/bootstrap");

        // Sửa từ "content" thành "bootstrap" để khớp với file bootstrap.html
        model.addAttribute("contentFragment", "bootstrap");
        return "layout";
    }
    @GetMapping("/pages/create")
    public String create(Model model) {
        model.addAttribute("pageTitle", "Thêm món");
        model.addAttribute("contentTemplate", "pages/create");
        model.addAttribute("contentFragment", "create");

        // Gửi một đối tượng MonAn mới tinh sang form
        model.addAttribute("monAn", new MonAn());
        return "layout";
    }

    // Hàm mới để xử lý việc lưu dữ liệu từ form gửi lên
    @PostMapping("/pages/create")
    public String saveMonAn(@ModelAttribute("monAn") MonAn monAn) {
        // Set trạng thái mặc định cho món mới
//        monAn.setTrangThai("Sẵn sàng");

        // Lưu đối tượng vào cơ sở dữ liệu
        monAnRepository.save(monAn);

        // Sau khi lưu thành công, tự động chuyển hướng về trang danh sách
        return "redirect:/pages/list";
    }
}