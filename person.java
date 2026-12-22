package vishnuvnair;

public class person {

	
		private String name;
		private int age;
		private String address;
		
		public person()
		{
			name= "unk";
			age=0;
			address="unk";
		}
		public void setName(String n)
		{
			this.name=n;
		}
		public void setAge(int a)
		{
			this.age=a;
		}
		public void setAdress(String ad)
		{
			this.address=ad;
		}
		public void setAll(String c,int b,String g)
		{
			this.name=c;
			this.age=b;
			this.address=g;
		}
		public String toString()
		{
			return "Name : "+name+ " age : "+age+ " address : "+address;
		}

}
