package htsSimulator;

import java.util.ArrayList;
import java.util.List;

public class ThemeList {
	private static final List<Theme> themes = new ArrayList<>();

	public ThemeList() {
		super();
	}
	
	

	public List<Theme> getThemes() {
		return themes;
	}
	
	public void addTheme(Theme theme) {
		if(theme!= null) {
			themes.add(theme);
		}
	}
	
	public Theme isThemeExit(String strCode) {
		int index = themes.indexOf(new Theme(strCode));
		if(index !=-1) return themes.get(index);
		return null;
	}	

}
