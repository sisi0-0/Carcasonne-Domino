package IG;


public class Point {
	private int x;
	private int y;
	public Point(int x,int y) {
		this.x=x;
		this.y=y;
	}
	@Override
	public boolean equals(Object p) {
		if(p instanceof Point) {
			Point tmp=(Point)p;
			return (tmp.x==this.x && tmp.y==this.y);
		}
		return false;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	@Override
	public String toString() {
		return ("Point: x="+x+" y="+y);
	}

}
