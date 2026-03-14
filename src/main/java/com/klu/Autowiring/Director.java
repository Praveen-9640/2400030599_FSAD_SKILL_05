package com.klu.Autowiring;

public class Director 
{
    private long did;
    private String dname;
    private int experience;
    private String nationality;

    public long getDid() {
        return did;
    }

    public String getDname() {
        return dname;
    }

    public int getExperience() {
        return experience;
    }

    public String getNationality() {
        return nationality;
    }

    public void setDid(long did) {
        this.did = did;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return "Director [did=" + did + ", dname=" + dname + ", experience=" + experience + ", nationality=" + nationality + "]";
    }
}