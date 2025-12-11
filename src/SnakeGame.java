import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;
import javax.swing.*;



public class SnakeGame extends JPanel implements ActionListener, KeyListener{
    private class Tile {
        int x;
        int y;

        Tile(int x, int y){
            this. x = x;
            this. y  = y;
        }
        
    }
    //List of instance variables

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    //Snake body
    Tile snakeHead;

    //Using ArrayList to build snake's body
    ArrayList snakeBody;

    //Snake apple
    Tile food;
    Random random;

    //Game timer
    Timer gameLoop;

    //Snake movement
    int velocityX;
    int velocityY;

    boolean gameOver = false;

    //Constructor 
    SnakeGame (int boardWidth, int boardHeight){
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;

        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));

        setBackground(Color.black);
        addKeyListener(this);

        setFocusable(true);

        snakeHead = new Tile ( 5, 5);
        snakeBody = new ArrayList<Tile>();
        food = new Tile(10, 10);
        random = new Random();
        placeFood();

        gameLoop = new Timer(100, this);
        gameLoop.start();

        //Movement
        velocityX = 0;
        velocityY = 0;


    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public boolean collision(Tile tile1, Tile tile2){
        return tile1.x == tile2.x && tile1.y == tile2.y;
    }

    public void draw(Graphics g){
        /*Creating the Grid
         * Format: (x1, x2, y1, y2)
         */

         //We no longer need the grid. 
        //for(int i = 0; i < boardWidth/tileSize; i++){
            //Vertical Lines
            // g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);

            // //Horizontal Lines
            // g.drawLine(0, i * tileSize , boardWidth, i * tileSize);
       // }
        
        //Drawing and placing the snake's food
        g.setColor(Color.red);
        // g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);
        g.fill3DRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize, true);

        //Drawing and placing the snake
        g.setColor(Color.GREEN);
        // g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        //Extending snakes body
        for(int i = 0; i < snakeBody.size(); i++){
            Tile snakePart = (SnakeGame.Tile) snakeBody.get(i);
            // g.fillRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize);
             g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize, true);
        }

        //Keeping score
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        if (gameOver){
            g.setColor(Color.red);
            g.drawString("Game Over: " + String.valueOf(snakeBody.size()), tileSize - 16, tileSize);
        }
        else{
            g.drawString("Score: " +  String.valueOf(snakeBody.size()), tileSize - 16, tileSize);
        }
    }

    public void placeFood() {
        /*This method places the food everytime
         * the game starts up
         */

        food.x = random.nextInt(boardWidth/tileSize);
        food.y = random.nextInt(boardHeight/tileSize);
        // food.y = random
    }

    public void move(){
        //eats food
        if (collision(snakeHead, food)){
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }
        
        

        //Controls the Snake's body
        for(int i = snakeBody.size() - 1; i >= 0; i--){
            Tile snakePart = (SnakeGame.Tile) snakeBody.get(i);

            if(i == 0){
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            }
            else {
                Tile prevSnakePart = (SnakeGame.Tile) snakeBody.get(i - 1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }
        //Controls the Snake's body
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //Game over Rules
        for(int i = 0; i < snakeBody.size(); i++){
            Tile snakePart = (SnakeGame.Tile) snakeBody.get(i);

            //Instance where snake collides with body
            if(collision(snakeHead, snakePart)){
                gameOver = true;
            }
        }

        if(snakeHead.x * tileSize < 0 || snakeHead.x * tileSize > boardWidth ||
            snakeHead.y * tileSize < 0 || snakeHead.y * tileSize > boardHeight){
                gameOver = true;
            }
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        move();

        /*Repaint is a function that is already
         * implemented that constantly recalls the 
         * draw function
         */
        repaint();

        if(gameOver){
            gameLoop.stop();
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1){
            velocityX = 0;
            velocityY = -1;
        }
        else if(e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1){
            velocityX = 0;
            velocityY = 1;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != -1){
            velocityX = -1;
            velocityY = 0;
        }
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1){
            velocityX = 1;
            velocityY = 0;
        }

    }


    @Override
    //Not using this function
    public void keyTyped(KeyEvent e) {
    }
    @Override
    //Not using this function
    public void keyReleased(KeyEvent e) {
    }
}
