package practisequestion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Question5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nums1[]={1,2,3,0,0,0};
        int nums2[]= {2,5,6};
        ArrayList a = new ArrayList();
        for(int i=0;i<nums1.length;i++)
        {
              a.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++)
        {
          a.add(nums2[i]);
        }
        
        Iterator<Integer> it = a.iterator();
        while(it.hasNext()) {
            if(it.next() == 0) {
                it.remove();
            }
        }
        a.sort(null);
       System.out.println(a);


	}

}
