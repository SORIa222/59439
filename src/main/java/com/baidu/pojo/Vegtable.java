package com.baidu.pojo;

public class Vegtable {
    private String shuCaiId;
    private String shuCaiName;
    private double jinJia;
    private double chuShiJiaGe;
    private int cunLiang;

    public Vegtable() {}

    public Vegtable(String shuCaiId, String shuCaiName, double jinJia, double chuShiJiaGe, int cunLiang) {
        this.shuCaiId = shuCaiId;
        this.shuCaiName = shuCaiName;
        this.jinJia = jinJia;
        this.chuShiJiaGe = chuShiJiaGe;
        this.cunLiang = cunLiang;
    }

    public boolean jianShaoCunLiang(int maiMaiShuLiang) {
        if (maiMaiShuLiang <= 0 || this.cunLiang < maiMaiShuLiang) {
            return false;
        }
        this.cunLiang -= maiMaiShuLiang;
        return true;
    }

    public String getShuCaiId() {
        return shuCaiId;
    }

    public void setShuCaiId(String shuCaiId) {
        this.shuCaiId = shuCaiId;
    }

    public String getShuCaiName() {
        return shuCaiName;
    }

    public void setShuCaiName(String shuCaiName) {
        this.shuCaiName = shuCaiName;
    }

    public double getJinJia() {
        return jinJia;
    }

    public void setJinJia(double jinJia) {
        this.jinJia = jinJia;
    }

    public double getChuShiJiaGe() {
        return chuShiJiaGe;
    }

    public void setChuShiJiaGe(double chuShiJiaGe) {
        this.chuShiJiaGe = chuShiJiaGe;
    }

    public int getCunLiang() {
        return cunLiang;
    }

    public void setCunLiang(int cunLiang) {
        this.cunLiang = cunLiang;
    }

    @Override
    public String toString() {
        return "蔬菜ID：" + shuCaiId + " | " +
                "名称：" + shuCaiName + " | " +
                "进价：" + jinJia + "元/斤 | " +
                "初始售价：" + chuShiJiaGe + "元/斤 | " +
                "存量：" + cunLiang + "斤";
    }
}