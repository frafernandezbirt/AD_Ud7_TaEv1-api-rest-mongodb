package eus.birt.dam.domain;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"documentName",
"documentDescription",
"templateType",
"locality",
"qualityQ",
"qualityIconDescription",
"accesibility",
"accesibilityIconDescription",
"phone",
"address",
"marks",
"physical",
"visual",
"auditive",
"intellectual",
"organic",
"qualityAssurance",
"tourismEmail",
"web",
"importance",
"room",
"productClub",
"visit",
"capacity",
"store",
"gastronomical",
"surfing",
"postalCode",
"restorationType",
"recomended",
"recomendedURLIcon",
"recomendedIconDescription",
"restaurant",
"bodega",
"michelinStar",
"repsolSun",
"latitudelongitude",
"latwgs84",
"lonwgs84",
"placename",
"municipality",
"municipalitycode",
"postalcode",
"territory",
"territorycode",
"country",
"countrycode",
"email",
"webpage",
"friendlyUrl",
"physicalUrl",
"dataXML",
"metadataXML",
"zipFile"
})
@Generated("jsonschema2pojo")

public class Restaurantes {
	
	@JsonProperty("documentName")
	private String documentName;
	@JsonProperty("documentDescription")
	private String documentDescription;
	@JsonProperty("templateType")
	private String templateType;
	@JsonProperty("locality")
	private String locality;
	@JsonProperty("qualityQ")
	private String qualityQ;
	@JsonProperty("qualityIconDescription")
	private String qualityIconDescription;
	@JsonProperty("accesibility")
	private String accesibility;
	@JsonProperty("accesibilityIconDescription")
	private String accesibilityIconDescription;
	@JsonProperty("phone")
	private String phone;
	@JsonProperty("address")
	private String address;
	@JsonProperty("marks")
	private String marks;
	@JsonProperty("physical")
	private String physical;
	@JsonProperty("visual")
	private String visual;
	@JsonProperty("auditive")
	private String auditive;
	@JsonProperty("intellectual")
	private String intellectual;
	@JsonProperty("organic")
	private String organic;
	@JsonProperty("qualityAssurance")
	private String qualityAssurance;
	@JsonProperty("tourismEmail")
	private String tourismEmail;
	@JsonProperty("web")
	private String web;
	@JsonProperty("importance")
	private String importance;
	@JsonProperty("room")
	private String room;
	@JsonProperty("productClub")
	private String productClub;
	@JsonProperty("visit")
	private String visit;
	@JsonProperty("capacity")
	private String capacity;
	@JsonProperty("store")
	private String store;
	@JsonProperty("gastronomical")
	private String gastronomical;
	@JsonProperty("surfing")
	private String surfing;
	@JsonProperty("postalCode")
	private String postalCode;
	@JsonProperty("restorationType")
	private String restorationType;
	@JsonProperty("recomended")
	private String recomended;
	@JsonProperty("recomendedURLIcon")
	private String recomendedURLIcon;
	@JsonProperty("recomendedIconDescription")
	private String recomendedIconDescription;
	@JsonProperty("restaurant")
	private String restaurant;
	@JsonProperty("bodega")
	private String bodega;
	@JsonProperty("michelinStar")
	private String michelinStar;
	@JsonProperty("repsolSun")
	private String repsolSun;
	@JsonProperty("latitudelongitude")
	private String latitudelongitude;
	@JsonProperty("latwgs84")
	private String latwgs84;
	@JsonProperty("lonwgs84")
	private String lonwgs84;
	@JsonProperty("placename")
	private String placename;
	@JsonProperty("municipality")
	private String municipality;
	@JsonProperty("municipalitycode")
	private String municipalitycode;
	@JsonProperty("postalcode")
	private String postalcode;
	@JsonProperty("territory")
	private String territory;
	@JsonProperty("territorycode")
	private String territorycode;
	@JsonProperty("country")
	private String country;
	@JsonProperty("countrycode")
	private String countrycode;
	@JsonProperty("email")
	private String email;
	@JsonProperty("webpage")
	private String webpage;
	@JsonProperty("friendlyUrl")
	private String friendlyUrl;
	@JsonProperty("physicalUrl")
	private String physicalUrl;
	@JsonProperty("dataXML")
	private String dataXML;
	@JsonProperty("metadataXML")
	private String metadataXML;
	@JsonProperty("zipFile")
	private String zipFile;
	@JsonIgnore
	private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

	@JsonProperty("documentName")
	public String getDocumentName() {
	return documentName;
	}

	@JsonProperty("documentName")
	public void setDocumentName(String documentName) {
	this.documentName = documentName;
	}

	@JsonProperty("documentDescription")
	public String getDocumentDescription() {
	return documentDescription;
	}

	@JsonProperty("documentDescription")
	public void setDocumentDescription(String documentDescription) {
	this.documentDescription = documentDescription;
	}

	@JsonProperty("templateType")
	public String getTemplateType() {
	return templateType;
	}

	@JsonProperty("templateType")
	public void setTemplateType(String templateType) {
	this.templateType = templateType;
	}

	@JsonProperty("locality")
	public String getLocality() {
	return locality;
	}

	@JsonProperty("locality")
	public void setLocality(String locality) {
	this.locality = locality;
	}

	@JsonProperty("qualityQ")
	public String getQualityQ() {
	return qualityQ;
	}

	@JsonProperty("qualityQ")
	public void setQualityQ(String qualityQ) {
	this.qualityQ = qualityQ;
	}

	@JsonProperty("qualityIconDescription")
	public String getQualityIconDescription() {
	return qualityIconDescription;
	}

	@JsonProperty("qualityIconDescription")
	public void setQualityIconDescription(String qualityIconDescription) {
	this.qualityIconDescription = qualityIconDescription;
	}

	@JsonProperty("accesibility")
	public String getAccesibility() {
	return accesibility;
	}

	@JsonProperty("accesibility")
	public void setAccesibility(String accesibility) {
	this.accesibility = accesibility;
	}

	@JsonProperty("accesibilityIconDescription")
	public String getAccesibilityIconDescription() {
	return accesibilityIconDescription;
	}

	@JsonProperty("accesibilityIconDescription")
	public void setAccesibilityIconDescription(String accesibilityIconDescription) {
	this.accesibilityIconDescription = accesibilityIconDescription;
	}

	@JsonProperty("phone")
	public String getPhone() {
	return phone;
	}

	@JsonProperty("phone")
	public void setPhone(String phone) {
	this.phone = phone;
	}

	@JsonProperty("address")
	public String getAddress() {
	return address;
	}

	@JsonProperty("address")
	public void setAddress(String address) {
	this.address = address;
	}

	@JsonProperty("marks")
	public String getMarks() {
	return marks;
	}

	@JsonProperty("marks")
	public void setMarks(String marks) {
	this.marks = marks;
	}

	@JsonProperty("physical")
	public String getPhysical() {
	return physical;
	}

	@JsonProperty("physical")
	public void setPhysical(String physical) {
	this.physical = physical;
	}

	@JsonProperty("visual")
	public String getVisual() {
	return visual;
	}

	@JsonProperty("visual")
	public void setVisual(String visual) {
	this.visual = visual;
	}

	@JsonProperty("auditive")
	public String getAuditive() {
	return auditive;
	}

	@JsonProperty("auditive")
	public void setAuditive(String auditive) {
	this.auditive = auditive;
	}

	@JsonProperty("intellectual")
	public String getIntellectual() {
	return intellectual;
	}

	@JsonProperty("intellectual")
	public void setIntellectual(String intellectual) {
	this.intellectual = intellectual;
	}

	@JsonProperty("organic")
	public String getOrganic() {
	return organic;
	}

	@JsonProperty("organic")
	public void setOrganic(String organic) {
	this.organic = organic;
	}

	@JsonProperty("qualityAssurance")
	public String getQualityAssurance() {
	return qualityAssurance;
	}

	@JsonProperty("qualityAssurance")
	public void setQualityAssurance(String qualityAssurance) {
	this.qualityAssurance = qualityAssurance;
	}

	@JsonProperty("tourismEmail")
	public String getTourismEmail() {
	return tourismEmail;
	}

	@JsonProperty("tourismEmail")
	public void setTourismEmail(String tourismEmail) {
	this.tourismEmail = tourismEmail;
	}

	@JsonProperty("web")
	public String getWeb() {
	return web;
	}

	@JsonProperty("web")
	public void setWeb(String web) {
	this.web = web;
	}

	@JsonProperty("importance")
	public String getImportance() {
	return importance;
	}

	@JsonProperty("importance")
	public void setImportance(String importance) {
	this.importance = importance;
	}

	@JsonProperty("room")
	public String getRoom() {
	return room;
	}

	@JsonProperty("room")
	public void setRoom(String room) {
	this.room = room;
	}

	@JsonProperty("productClub")
	public String getProductClub() {
	return productClub;
	}

	@JsonProperty("productClub")
	public void setProductClub(String productClub) {
	this.productClub = productClub;
	}

	@JsonProperty("visit")
	public String getVisit() {
	return visit;
	}

	@JsonProperty("visit")
	public void setVisit(String visit) {
	this.visit = visit;
	}

	@JsonProperty("capacity")
	public String getCapacity() {
	return capacity;
	}

	@JsonProperty("capacity")
	public void setCapacity(String capacity) {
	this.capacity = capacity;
	}

	@JsonProperty("store")
	public String getStore() {
	return store;
	}

	@JsonProperty("store")
	public void setStore(String store) {
	this.store = store;
	}

	@JsonProperty("gastronomical")
	public String getGastronomical() {
	return gastronomical;
	}

	@JsonProperty("gastronomical")
	public void setGastronomical(String gastronomical) {
	this.gastronomical = gastronomical;
	}

	@JsonProperty("surfing")
	public String getSurfing() {
	return surfing;
	}

	@JsonProperty("surfing")
	public void setSurfing(String surfing) {
	this.surfing = surfing;
	}

	@JsonProperty("postalCode")
	public String getPostalCode() {
	return postalCode;
	}

	@JsonProperty("postalCode")
	public void setPostalCode(String postalCode) {
	this.postalCode = postalCode;
	}

	@JsonProperty("restorationType")
	public String getRestorationType() {
	return restorationType;
	}

	@JsonProperty("restorationType")
	public void setRestorationType(String restorationType) {
	this.restorationType = restorationType;
	}

	@JsonProperty("recomended")
	public String getRecomended() {
	return recomended;
	}

	@JsonProperty("recomended")
	public void setRecomended(String recomended) {
	this.recomended = recomended;
	}

	@JsonProperty("recomendedURLIcon")
	public String getRecomendedURLIcon() {
	return recomendedURLIcon;
	}

	@JsonProperty("recomendedURLIcon")
	public void setRecomendedURLIcon(String recomendedURLIcon) {
	this.recomendedURLIcon = recomendedURLIcon;
	}

	@JsonProperty("recomendedIconDescription")
	public String getRecomendedIconDescription() {
	return recomendedIconDescription;
	}

	@JsonProperty("recomendedIconDescription")
	public void setRecomendedIconDescription(String recomendedIconDescription) {
	this.recomendedIconDescription = recomendedIconDescription;
	}

	@JsonProperty("restaurant")
	public String getRestaurant() {
	return restaurant;
	}

	@JsonProperty("restaurant")
	public void setRestaurant(String restaurant) {
	this.restaurant = restaurant;
	}

	@JsonProperty("bodega")
	public String getBodega() {
	return bodega;
	}

	@JsonProperty("bodega")
	public void setBodega(String bodega) {
	this.bodega = bodega;
	}

	@JsonProperty("michelinStar")
	public String getMichelinStar() {
	return michelinStar;
	}

	@JsonProperty("michelinStar")
	public void setMichelinStar(String michelinStar) {
	this.michelinStar = michelinStar;
	}

	@JsonProperty("repsolSun")
	public String getRepsolSun() {
	return repsolSun;
	}

	@JsonProperty("repsolSun")
	public void setRepsolSun(String repsolSun) {
	this.repsolSun = repsolSun;
	}

	@JsonProperty("latitudelongitude")
	public String getLatitudelongitude() {
	return latitudelongitude;
	}

	@JsonProperty("latitudelongitude")
	public void setLatitudelongitude(String latitudelongitude) {
	this.latitudelongitude = latitudelongitude;
	}

	@JsonProperty("latwgs84")
	public String getLatwgs84() {
	return latwgs84;
	}

	@JsonProperty("latwgs84")
	public void setLatwgs84(String latwgs84) {
	this.latwgs84 = latwgs84;
	}

	@JsonProperty("lonwgs84")
	public String getLonwgs84() {
	return lonwgs84;
	}

	@JsonProperty("lonwgs84")
	public void setLonwgs84(String lonwgs84) {
	this.lonwgs84 = lonwgs84;
	}

	@JsonProperty("placename")
	public String getPlacename() {
	return placename;
	}

	@JsonProperty("placename")
	public void setPlacename(String placename) {
	this.placename = placename;
	}

	@JsonProperty("municipality")
	public String getMunicipality() {
	return municipality;
	}

	@JsonProperty("municipality")
	public void setMunicipality(String municipality) {
	this.municipality = municipality;
	}

	@JsonProperty("municipalitycode")
	public String getMunicipalitycode() {
	return municipalitycode;
	}

	@JsonProperty("municipalitycode")
	public void setMunicipalitycode(String municipalitycode) {
	this.municipalitycode = municipalitycode;
	}

	@JsonProperty("postalcode")
	public String getPostalcode() {
	return postalcode;
	}

	@JsonProperty("postalcode")
	public void setPostalcode(String postalcode) {
	this.postalcode = postalcode;
	}

	@JsonProperty("territory")
	public String getTerritory() {
	return territory;
	}

	@JsonProperty("territory")
	public void setTerritory(String territory) {
	this.territory = territory;
	}

	@JsonProperty("territorycode")
	public String getTerritorycode() {
	return territorycode;
	}

	@JsonProperty("territorycode")
	public void setTerritorycode(String territorycode) {
	this.territorycode = territorycode;
	}

	@JsonProperty("country")
	public String getCountry() {
	return country;
	}

	@JsonProperty("country")
	public void setCountry(String country) {
	this.country = country;
	}

	@JsonProperty("countrycode")
	public String getCountrycode() {
	return countrycode;
	}

	@JsonProperty("countrycode")
	public void setCountrycode(String countrycode) {
	this.countrycode = countrycode;
	}

	@JsonProperty("email")
	public String getEmail() {
	return email;
	}

	@JsonProperty("email")
	public void setEmail(String email) {
	this.email = email;
	}

	@JsonProperty("webpage")
	public String getWebpage() {
	return webpage;
	}

	@JsonProperty("webpage")
	public void setWebpage(String webpage) {
	this.webpage = webpage;
	}

	@JsonProperty("friendlyUrl")
	public String getFriendlyUrl() {
	return friendlyUrl;
	}

	@JsonProperty("friendlyUrl")
	public void setFriendlyUrl(String friendlyUrl) {
	this.friendlyUrl = friendlyUrl;
	}

	@JsonProperty("physicalUrl")
	public String getPhysicalUrl() {
	return physicalUrl;
	}

	@JsonProperty("physicalUrl")
	public void setPhysicalUrl(String physicalUrl) {
	this.physicalUrl = physicalUrl;
	}

	@JsonProperty("dataXML")
	public String getDataXML() {
	return dataXML;
	}

	@JsonProperty("dataXML")
	public void setDataXML(String dataXML) {
	this.dataXML = dataXML;
	}

	@JsonProperty("metadataXML")
	public String getMetadataXML() {
	return metadataXML;
	}

	@JsonProperty("metadataXML")
	public void setMetadataXML(String metadataXML) {
	this.metadataXML = metadataXML;
	}

	@JsonProperty("zipFile")
	public String getZipFile() {
	return zipFile;
	}

	@JsonProperty("zipFile")
	public void setZipFile(String zipFile) {
	this.zipFile = zipFile;
	}

	@JsonAnyGetter
	public Map<String, Object> getAdditionalProperties() {
	return this.additionalProperties;
	}

	@JsonAnySetter
	public void setAdditionalProperty(String name, Object value) {
	this.additionalProperties.put(name, value);
	}


}
