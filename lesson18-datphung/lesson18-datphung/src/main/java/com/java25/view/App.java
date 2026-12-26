package com.java25.view;

import com.java25.service.ItemGroupService;
import com.java25.service.ItemGroupServiceImpl;
import com.java25.service.ItemService;
import com.java25.service.ItemServiceImpl;

import java.time.LocalDate;
import java.time.Month;

import static com.java25.utils.PrintUtils.*;

/**
 * Hello world!
 */
public class App {

    private static ItemService itemService;
    private static ItemGroupService itemGroupService;

    static {
        itemService = new ItemServiceImpl();
        itemGroupService = new ItemGroupServiceImpl();
    }

    public static void main(String[] args) {
//        generate("1. Liệt kê các mặt hàng được bán trong ngày bất kỳ. Với ngày bán là tham số\n" +
//                "truyền vào.", itemService.findItemSoldByDate(LocalDate.of(2026, 4,18)));

//        generate("2. Thống kê số lượng mặt hàng đang tồn kho của mỗi loại hàng, biết rằng hàng\n" +
//                "tồn kho là số mặt hàng còn lại trong hệ thống",itemGroupService.statisticInventory());

//        generate("Liệt kê top 3 mặt hàng được bán nhiều nhất của năm bất kỳ. Với năm là\n" +
//                "tham số truyền vào.\n" +
//                "Nếu có nhiều hơn 3 mặt hàng có số lượng nhiều nhất bằng nhau, chọn mặt\n" +
//                "hàng có mã mặt hàng lớn hơn",itemService.findTopSoldItem(2026));

        generate("4.", itemService.getComplexQuery());

        generate("5. 5. Liệt kê thông tin các nhân viên có mức lương cao hơn người quản lý, biết\n" +
                "rằng người quản lý cũng là một nhân viên, các quản lý mức cao nhất không\n" +
                "được quản lý bởi người khác", null);
    }
}
