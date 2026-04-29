package com.baidu.pojo;

import com.baidu.util.GsonShuJuCaoZuo;
import com.google.gson.reflect.TypeToken;

import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class CaiDianMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CaiDian caiDian = new CaiDian();
        GsonShuJuCaoZuo dataUtil=null;
        try {
            dataUtil=new GsonShuJuCaoZuo();
            dataUtil.readProfitData(caiDian);
        }catch (Exception e){
            e.printStackTrace();
        }

        try {
            if (dataUtil!=null){
                TypeToken<List<Vegtable>> typeToken = new TypeToken<List<Vegtable>>() {};
                List<Vegtable> vegList = (List<Vegtable>) dataUtil.readObject(typeToken);
                if(vegList != null){
                    for (Vegtable veg : vegList) {
                        caiDian.addShuCai(veg);
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        while (true) {
            System.out.println("\n当前时间：" + LocalTime.now());
            System.out.println("1 新增蔬菜");
            System.out.println("2 删除蔬菜");
            System.out.println("3 查看所有蔬菜");
            System.out.println("4 修改蔬菜存量");
            System.out.println("5 下单购买蔬菜");
            System.out.println("6 查看收益利润");
            System.out.println("7 退出系统");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                continue;
            }

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    Vegtable veg = new Vegtable();
                    System.out.print("输入蔬菜ID：");
                    veg.setShuCaiId(sc.nextLine());
                    System.out.print("输入蔬菜名称：");
                    veg.setShuCaiName(sc.nextLine());
                    System.out.print("输入进价（元/斤）：");
                    veg.setJinJia(sc.nextDouble());
                    sc.nextLine();
                    System.out.print("输入6点初始售价（元/斤）：");
                    veg.setChuShiJiaGe(sc.nextDouble());
                    sc.nextLine();
                    System.out.print("输入存量（斤）：");
                    veg.setCunLiang(sc.nextInt());
                    sc.nextLine();

                    boolean addFlag = caiDian.addShuCai(veg);
                    if (addFlag) {
                        if (dataUtil != null) {
                            try {
                                dataUtil.writeObject(caiDian.getShuCaiList());
                                System.out.println("蔬菜新增成功！数据已自动保存");
                            } catch (Exception e) {
                                e.printStackTrace();
                                System.out.println("蔬菜新增成功，但数据保存失败");
                            }
                        } else {
                            System.out.println("蔬菜新增成功！");
                        }
                    } else {
                        System.out.println("蔬菜ID重复，新增失败！");
                    }
                    break;

                case 2:
                    System.out.print("输入要删除的蔬菜ID：");
                    String delId = sc.nextLine();
                    boolean delFlag = caiDian.deleteShuCai(delId);
                    System.out.println(delFlag ? "蔬菜删除成功！" : "蔬菜ID不存在，删除失败！");
                    break;

                case 3:
                    List<String> shuCaiInfoList = caiDian.getAllShuCaiWithPrice();
                    if (shuCaiInfoList.isEmpty()) {
                        System.out.println("暂无蔬菜数据！");
                    } else {
                        System.out.println("所有蔬菜信息 ");
                        for (String info : shuCaiInfoList) {
                            System.out.println(info);
                        }
                    }
                    break;

                case 4:
                    System.out.print("输入要修改存量的蔬菜ID：");
                    String updateId = sc.nextLine();
                    System.out.print("输入新存量（斤）：");
                    int newCunLiang = sc.nextInt();
                    sc.nextLine();

                    boolean updateFlag = caiDian.updateCunLiang(updateId, newCunLiang);

                    break;

                case 5:
                    System.out.print("输入要购买的蔬菜ID：");
                    String buyId = sc.nextLine();
                    System.out.print("输入购买数量（斤）：");
                    int buyNum = sc.nextInt();
                    sc.nextLine();

                    String buyResult = caiDian.buyShuCai(buyId, buyNum);
                    System.out.println(buyResult);
                    break;

                case 6:
                    String profitInfo = caiDian.getProfitInfo();
                    System.out.println(profitInfo);
                    break;

                case 7:
                    try {
                        if(dataUtil != null){
                            dataUtil.writeObject(caiDian.getShuCaiList());
                            dataUtil.writeProfitData(caiDian);
                        }
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    sc.close();
                    return;

                default:
            }
        }
    }
}