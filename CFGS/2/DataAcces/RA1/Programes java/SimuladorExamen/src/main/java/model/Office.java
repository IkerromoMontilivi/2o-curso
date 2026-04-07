package model;

public class Office {
	private String _officeCode;
	private String _city;
	private String _postalCode;
	
	public Office(String _officeCode, String _city, String _postalCode) {
		this._officeCode = _officeCode;
		this._city = _city;
		this._postalCode = _postalCode;
	}
	
	public String get_officeCode() {
		return _officeCode;
	}
	public void set_officeCode(String _officeCode) {
		this._officeCode = _officeCode;
	}
	public String get_city() {
		return _city;
	}
	public void set_city(String _city) {
		this._city = _city;
	}
	public String get_postalCode() {
		return _postalCode;
	}
	public void set_postalCode(String _postalCode) {
		this._postalCode = _postalCode;
	}
	
	public String toString() {
		return _officeCode + ";" + _city + ";" + _postalCode;
		
	}

}
