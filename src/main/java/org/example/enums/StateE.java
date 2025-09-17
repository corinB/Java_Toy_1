package org.example.enums;

public enum StateE {
    AVAILABLE("Available", "판매중"),
    RESERVED("Reserved", "예약중"),
    SOLD("Sold", "판매완료"),
    IN_MAINTENANCE("In Maintenance", "정비중"),
    SCRAPPED("Scrapped", "폐차");

    private final String englishName;
    private final String koreanName;

    StateE(String englishName, String koreanName) {
        this.englishName = englishName;
        this.koreanName = koreanName;
    }


    public String getEnglishName() {
        return englishName;
    }

    public String getKoreanName() {
        return koreanName;
    }

    public static StateE getByName(String name) {
        for (StateE state : StateE.values()) {
            if (state.getEnglishName().equals(name)) {
                return state;
            }
        }
        return null;
    }
}
