package nz.ac.vuw.ecs.swen225.gp7.domain;

public enum Direction {
	None(0,0){},
	  Up(0,-1){ 
	    Direction unUp(){return None;}
	  },
	  Right(+1,0){
	    Direction unRight(){return None;}
	  },
	  Down(0,+1){
	    Direction unDown(){return None;}
	  },
	  Left(-1,0){
	    Direction unLeft(){return None;}
	  };
	  private int x;
	  private int y;
	  Direction up(){return Up;}
	  Direction right(){return Right;}
	  Direction down(){return Down;}
	  Direction left(){return Left;}
	  Direction unUp(){return this;}
	  Direction unRight(){return this;}
	  Direction unDown(){return this;}
	  Direction unLeft(){return this;}
	  int getX() {return this.x;}
	  int getY() {return this.y;}
	  Direction(int x,int y){ 
		  this.x=x;
		  this.y=y;
	  }
}

