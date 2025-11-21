package org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects;

public enum Category {
    INFECTIOUS(1, "INFECTIOUS"),
    CARDIOVASCULAR(2, "CARDIOVASCULAR"),
    GASTROINTESTINAL(3, "GASTROINTESTINAL"),
    MUSCULOSKELETAL(4, "MUSCULOSKELETAL"),
    NEUROLOGICAL(5, "NEUROLOGICAL"),
    RESPIRATORY(6, "RESPIRATORY"),
    MENTAL(7, "MENTAL"),
    IMMUNE(8, "IMMUNE"),
    ;

    private final int id;
    private final String name;

    Category(int id, String name){
        this.id=id;
        this.name=name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public static Category fromName(String name){
        for (Category category : Category.values()){
            if (category.getName().equalsIgnoreCase(name)){
                return category;
            }
        }
        throw new IllegalArgumentException("Invalid category name" + name);
    }
}
