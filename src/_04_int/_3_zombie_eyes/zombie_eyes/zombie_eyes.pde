PImage face;
void setup() {
  size(500,750);
  face = loadImage("zombie.png");
  face.resize(width, height);
  image(face, 0, 0);
}
void draw() {
  fill(255,0,0);
  ellipse(73, 188,60, 60);
  fill(0,0,0);
  ellipse(73, 188,5,5);
  if(mousePressed){
    System.out.println(mouseX+" "+mouseY);
  }
}
