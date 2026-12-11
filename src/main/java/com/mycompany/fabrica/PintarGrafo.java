package com.mycompany.fabrica;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class PintarGrafo extends JPanel {
    private Sala sala;
    private final int rows = 6;
    private final int cols = 6;
    private final int panelSize = 700;  // Tamanho total do painel
    private final int cellSize = panelSize / cols;  // Tamanho de cada célula
    private int[][] visitados;
    private int xAlvo;
    private int yAlvo;
    
    PintarGrafo(Sala pSala){
        this.sala = pSala;
        this.visitados = new int[this.sala.getLinha()][this.sala.getColuna()];
        this.xAlvo=-1;
        this.yAlvo=-1;
    }
    
    public void setXYalvo(int pxAlvo, int pyAlvo){
        this.xAlvo=pxAlvo;
        this.yAlvo=pyAlvo;
    }
    
    public void setVisitado(int x, int y){
        this.visitados[x][y]=1;
    }
    
    public void resetVisitados(){
        for(int i=0;i<this.sala.getLinha();i++)
            for(int j=0; j<this.sala.getColuna();j++)
                this.visitados[i][j]=0;
        this.xAlvo=-1;
        this.yAlvo=-1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Convertendo para Graphics2D para definir a espessura das arestas
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(3)); // Definindo a espessura das arestas (3px)

        // Desenhar arestas (linhas horizontais, verticais e diagonais)
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Se o vértice atual for 2, não desenhar arestas ao redor
                if(sala.getSala()[row][col] == 2) {
                    continue;
                }

                // Coordenadas do centro da célula
                int x = col * cellSize + cellSize / 2;
                int y = row * cellSize + cellSize / 2;

                g2d.setColor(Color.BLACK);

                // Aresta para o vértice à direita (se houver e o próximo vértice não for 2)
                if (col < cols - 1 && sala.getSala()[row][col + 1] != 2) {
                    int xRight = (col + 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xRight, y);
                }

                // Aresta para o vértice à esquerda (se houver e o próximo vértice não for 2)
                if (col > 0 && sala.getSala()[row][col - 1] != 2) {
                    int xLeft = (col - 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xLeft, y);
                }

                // Aresta para o vértice abaixo (se houver e o próximo vértice não for 2)
                if (row < rows - 1 && sala.getSala()[row + 1][col] != 2) {
                    int yBelow = (row + 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, x, yBelow);
                }

                // Aresta para o vértice acima (se houver e o próximo vértice não for 2)
                if (row > 0 && sala.getSala()[row - 1][col] != 2) {
                    int yAbove = (row - 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, x, yAbove);
                }
                /*
                // Arestas Diagonais
                // Diagonal inferior direita
                if (row < rows - 1 && col < cols - 1 && sala.getSala()[row + 1][col + 1] != 2) {
                    int xDiagonalRight = (col + 1) * cellSize + cellSize / 2;
                    int yDiagonalBelow = (row + 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xDiagonalRight, yDiagonalBelow);
                }

                // Diagonal inferior esquerda
                if (row < rows - 1 && col > 0 && sala.getSala()[row + 1][col - 1] != 2) {
                    int xDiagonalLeft = (col - 1) * cellSize + cellSize / 2;
                    int yDiagonalBelow = (row + 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xDiagonalLeft, yDiagonalBelow);
                }

                // Diagonal superior direita
                if (row > 0 && col < cols - 1 && sala.getSala()[row - 1][col + 1] != 2) {
                    int xDiagonalRight = (col + 1) * cellSize + cellSize / 2;
                    int yDiagonalAbove = (row - 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xDiagonalRight, yDiagonalAbove);
                }

                // Diagonal superior esquerda
                if (row > 0 && col > 0 && sala.getSala()[row - 1][col - 1] != 2) {
                    int xDiagonalLeft = (col - 1) * cellSize + cellSize / 2;
                    int yDiagonalAbove = (row - 1) * cellSize + cellSize / 2;
                    g2d.drawLine(x, y, xDiagonalLeft, yDiagonalAbove);
                }*/
            }
        }
        
        // Desenhar vértices
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Coordenadas do centro da célula
                int x = col * cellSize + cellSize / 2;
                int y = row * cellSize + cellSize / 2;
                
                // Definir a cor de acordo com o valor do vértice
                if(this.sala.getSala()[row][col] == 0){
                    g2d.setColor(Color.BLUE);
                }
                if (this.sala.getSala()[row][col] == 1){
                    g2d.setColor(Color.ORANGE);
                }
             
                if(row==xAlvo && col==yAlvo){
                    g2d.setColor(Color.GREEN);
                }
                if(this.sala.getSala()[row][col] == 2){
                    g2d.setColor(Color.BLUE);
                }
                if(this.visitados[row][col]==1){
                    g2d.setColor(Color.DARK_GRAY);
                }
                
                // Desenhar o vértice (círculo)
                g2d.fillOval(x - 30, y - 30, 60, 60); 
            }
        }
        
        
       
        
    }
}
