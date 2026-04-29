package com.baidu.pojo;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CaiDian {
    private static final int KAI_SHou_ShiJian = 6;
    private static final double JIANG_Jia_BiLi = 0.9;
    private List<Vegtable> shuCaiList = new ArrayList<>();
    private double totalSales = 0.0;
    private double totalCost = 0.0;

    public boolean addShuCai(Vegtable veg) {
        boolean isExist = false;
        for (int i = 0; i < shuCaiList.size(); i++) {
            Vegtable v = shuCaiList.get(i);
            if (v.getShuCaiId().equals(veg.getShuCaiId())) {
                isExist = true;
                break;
            }
        }
        if (isExist) {
            return false;
        }
        shuCaiList.add(veg);
        return true;
    }

    public boolean deleteShuCai(String shuCaiId) {
        boolean deleted = false;
        Iterator<Vegtable> iterator = shuCaiList.iterator();
        while (iterator.hasNext()) {
            Vegtable v = iterator.next();
            if (v.getShuCaiId().equals(shuCaiId)) {
                iterator.remove();
                deleted = true;
                break;
            }
        }
        return deleted;
    }

    public List<String> getAllShuCaiWithPrice() {
        List<String> result = new ArrayList<>();
        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();

        for (int i = 0; i < shuCaiList.size(); i++) {
            Vegtable veg = shuCaiList.get(i);
            double shiShiJia = calculateShiShiJia(veg, currentHour);
            int jiangJiaCiShu = calculateJiangJiaCiShu(currentHour);

            if (currentHour < KAI_SHou_ShiJian) {
                result.add(veg.toString() + " | 状态：未到开售时间");
            } else {
                result.add(veg.toString() + " | " +
                        "实时售价：" + String.format("%.2f", shiShiJia) + "元/斤 | " +
                        "降价次数：" + jiangJiaCiShu + "次（累计降" + (jiangJiaCiShu * 10) + "%）");
            }
        }
        return result;
    }

    public boolean updateCunLiang(String shuCaiId, int newCunLiang) {
        Vegtable target = findShuCaiById(shuCaiId);
        if (target != null) {
            target.setCunLiang(newCunLiang);
            return true;
        }
        return false;
    }

    public String buyShuCai(String shuCaiId, int buyNum) {
        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();

        if (currentHour < KAI_SHou_ShiJian) {
            return "无法购买";
        }

        Vegtable target = findShuCaiById(shuCaiId);
        if (target == null) {
            return "不存在";
        }
        Vegtable veg = target;

        boolean deductSuccess = veg.jianShaoCunLiang(buyNum);
        if (!deductSuccess) {
            return "购买失败：存量不足（当前存量：" + veg.getCunLiang() + "斤，需购买：" + buyNum + "斤）";
        }

        double shiShiJia = calculateShiShiJia(veg, currentHour);
        double total = shiShiJia * buyNum;

        totalSales += total;
        totalCost += veg.getJinJia() * buyNum;

        return "购买成功！\n蔬菜名称：" + veg.getShuCaiName() +
                "\n购买数量：" + buyNum + "斤" +
                "\n实时单价：" + String.format("%.2f", shiShiJia) + "元/斤" +
                "\n总价：" + String.format("%.2f", total) + "元" +
                "\n剩余存量：" + veg.getCunLiang() + "斤";
    }


    public double calculateTotalProfit() {
        return totalSales - totalCost;
    }

    public String getProfitInfo() {
        double profit = calculateTotalProfit();
        return " 收益利润统计 \n" +
                "总销售额：" + String.format("%.2f", totalSales) + "元\n" +
                "总成本（进价）：" + String.format("%.2f", totalCost) + "元\n" +
                "总利润：" + String.format("%.2f", profit) + "元\n";
    }

    private Vegtable findShuCaiById(String shuCaiId) {
        Vegtable target = null;
        for (int i = 0; i < shuCaiList.size(); i++) {
            Vegtable v = shuCaiList.get(i);
            if (v.getShuCaiId().equals(shuCaiId)) {
                target = v;
                break;
            }
        }
        return target;
    }

    private int calculateJiangJiaCiShu(int currentHour) {
        if (currentHour < KAI_SHou_ShiJian) {
            return 0;
        }
        return (currentHour - KAI_SHou_ShiJian) / 2;
    }

    private double calculateShiShiJia(Vegtable veg, int currentHour) {
        if (currentHour < KAI_SHou_ShiJian) {
            return 0.0;
        }
        int jiangJiaCiShu = calculateJiangJiaCiShu(currentHour);
        return veg.getChuShiJiaGe() * Math.pow(JIANG_Jia_BiLi, jiangJiaCiShu);
    }

    public List<Vegtable> getShuCaiList() {
        return new ArrayList<>(shuCaiList);
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}