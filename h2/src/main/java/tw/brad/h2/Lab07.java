package tw.brad.h2;

import tw.brad.h2.entity.User;

public class Lab07 {

	public static void main(String[] args) {
	
	        
	        // 1. 強制一定要給名字 "Brad" (必填)
	        User u1 = new User.UserBuilder("Brad")
	        			.id(1)
	                    .age(18)           // 選填
	                    .gender(true)      // 選填
	                    .build();          // 打包！
	        
	        // 2. 第二種方法
	        User u2 = User.builder("Anna")
	        		.id(2)
	        		.age(26)
	        		.gender(false)
	        		.build();

	        System.out.println(u1.getName() + ":" + u1.getAge());
	        System.out.println(u2.getId() + ":" + u2.getName() + ":" + u2.getAge());
	    

	}

}
