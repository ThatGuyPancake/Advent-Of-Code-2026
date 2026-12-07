import p5 from "p5";

// Placeholder: a star that follows the mouse. Replace it once day 1 is solved.
new p5((p: p5) => {
  p.setup = () => {
    p.createCanvas(600, 400);
    p.textAlign(p.CENTER, p.CENTER);
    p.textSize(48);
  };

  p.draw = () => {
    p.background(15, 15, 35);
    p.fill(255, 255, 102);
    p.text("*", p.mouseX || p.width / 2, p.mouseY || p.height / 2);
  };
});
