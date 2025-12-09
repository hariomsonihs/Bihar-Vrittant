package codevora.biharvrittant.bihar.models;

import org.osmdroid.util.GeoPoint;
import java.util.List;

public class BiharDistrict {
    private String name;
    private String englishName;
    private GeoPoint center;
    private String population;
    private String area;
    private String headquarters;
    private String famousFor;
    private List<GeoPoint> boundaryPoints;

    public BiharDistrict(String name, String englishName, GeoPoint center, 
                        String population, String area, String headquarters, 
                        String famousFor, List<GeoPoint> boundaryPoints) {
        this.name = name;
        this.englishName = englishName;
        this.center = center;
        this.population = population;
        this.area = area;
        this.headquarters = headquarters;
        this.famousFor = famousFor;
        this.boundaryPoints = boundaryPoints;
    }

    // Getters
    public String getName() { return name; }
    public String getEnglishName() { return englishName; }
    public GeoPoint getCenter() { return center; }
    public String getPopulation() { return population; }
    public String getArea() { return area; }
    public String getHeadquarters() { return headquarters; }
    public String getFamousFor() { return famousFor; }
    public List<GeoPoint> getBoundaryPoints() { return boundaryPoints; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEnglishName(String englishName) { this.englishName = englishName; }
    public void setCenter(GeoPoint center) { this.center = center; }
    public void setPopulation(String population) { this.population = population; }
    public void setArea(String area) { this.area = area; }
    public void setHeadquarters(String headquarters) { this.headquarters = headquarters; }
    public void setFamousFor(String famousFor) { this.famousFor = famousFor; }
    public void setBoundaryPoints(List<GeoPoint> boundaryPoints) { this.boundaryPoints = boundaryPoints; }
}