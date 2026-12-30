package hrm.model;

public class Company {

    private String name        = "ABC Corporation";
    private String vision      = "";
    private String mission     = "";
    private String objectives  = "";
    private String values      = "";
    private String motto       = "";

    public Company() {}

    public String getName()       { return name; }
    public void   setName(String s){ this.name = s; }

    public String getVision()      { return vision; }
    public void   setVision(String s){ this.vision = s; }

    public String getMission()      { return mission; }
    public void   setMission(String s){ this.mission = s; }

    public String getObjectives()      { return objectives; }
    public void   setObjectives(String s){ this.objectives = s; }

    public String getValues()      { return values; }
    public void   setValues(String s){ this.values = s; }

    public String getMotto()      { return motto; }
    public void   setMotto(String s){ this.motto = s; }
}
