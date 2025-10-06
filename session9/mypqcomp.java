package session9;

import java.util.*;

public class mypqcomp implements Comparator<myvar>{

	@Override
	public int compare(myvar o1, myvar o2) {
		// TODO Auto-generated method stub
		return o1.i - o2.i;
	}

}
