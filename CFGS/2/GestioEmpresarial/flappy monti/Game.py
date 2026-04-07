import pygame
import sys
from Bird import Bird
from Pipe import Pipe
from Pantalla import Pantalla
from Globals import *

class Game:
    def __init__(self):
        self.pantalla = Pantalla()
        self.game_over = False
        self.saltar_abans = False 
        
        self.bird = Bird(100, SCREEN_HEIGHT // 2)

        # Leer tuberias
        self.pipes = []
        self.cargar_tuberias()
    
    def cargar_tuberias(self):
        with open("level.txt", "r") as f:
            lines = f.readlines()
        
        x = SCREEN_WIDTH
        for line in lines:
            line = line.strip()
            if line:
                parts = line.split(';')
                t_arriba = int(parts[0])
                t_abajo = int(parts[1])
                
                tuberia = Pipe(x, t_arriba, t_abajo)
                self.pipes.append(tuberia)
                x += PIPE_GAP
    
    def run(self):
        while self.pantalla.running:
            
            # Leer teclado
            tecles = self.pantalla.llegir_teclat()
            
            

            # salir al pulsar esc
            if tecles[pygame.K_ESCAPE]:
                self.pantalla.running = False
                pygame.quit()
                sys.exit()
            
            # el juego
            if not self.game_over:
                
                saltar_ara = tecles[pygame.K_SPACE]

                # saltar
                if saltar_ara and not self.saltar_abans:
                    self.bird.jump()

                self.saltar_abans = saltar_ara

                # Mover Bird
                self.bird.update()
                
                # Mover tuberies
                for t in self.pipes:
                    t.update()
                
                
                # Comprovar si toca el techo o el suelo
                if self.bird.y < 0 or self.bird.y + 30 > SCREEN_HEIGHT:
                    self.game_over = True
                
                # Comprovar si toca tuberias
                for t in self.pipes:
                    if t.collides_with(self.bird.x, self.bird.y, 30, 30):
                        self.game_over = True
                        break
            
            self.pantalla.netejar()
            
            # dibujar tuberias
            for t in self.pipes:
                t.draw(self.pantalla.screen)
            
            # Dibujar Bird
            self.pantalla.pintar_rectangle(
                self.bird.x, self.bird.y, 
                self.bird.width, self.bird.height, 
                self.bird.color
            )
            
            # Pantalla Game Over
            if self.game_over:
                font = pygame.font.Font(None, 74)
                text = font.render("GAME OVER", True, (255, 0, 0))
                self.pantalla.screen.blit(text, (SCREEN_WIDTH//2 - 150, SCREEN_HEIGHT//2))

                if tecles[pygame.K_r]:
                    self.__init__()  # Reiniciar el juego
            
            self.pantalla.render()
            # Esperar al siguiente frame
            pygame.time.delay(1000 // FPS)


game = Game()
game.run()