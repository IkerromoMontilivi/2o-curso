import pygame
from Globals import *
from GameObject import GameObject

class Pipe(GameObject):
    def __init__(self, x, top_percent, bottom_percent):
        super().__init__(x, 0)
        self.x = x
        self.top_percent = top_percent
        self.bottom_percent = bottom_percent
        self.speed = PIPE_SPEED
    
    def update(self):
        self.x -= self.speed
    
    def draw(self, pantalla):
        # Tuberia de arriba
        if self.top_percent > 0:
            alcada = (self.top_percent / 100) * SCREEN_HEIGHT
            pygame.draw.rect(pantalla, (0, 255, 0), (self.x, 0, PIPE_WIDTH, alcada))
        
        # Tuberia de abajo
        if self.bottom_percent > 0:
            alcada = (self.bottom_percent / 100) * SCREEN_HEIGHT
            y = SCREEN_HEIGHT - alcada
            pygame.draw.rect(pantalla, (0, 255, 0), (self.x, y, PIPE_WIDTH, alcada))
    
    def collides_with(self, bird_x, bird_y, bird_w, bird_h):
        colision = False
        # Colision tuberia de arriba
        if self.top_percent > 0:
            alcada_top = (self.top_percent / 100) * SCREEN_HEIGHT
            if (bird_x + bird_w > self.x and bird_x < self.x + PIPE_WIDTH and
                bird_y < alcada_top):
                colision = True
        
        # Colision tuberia de abajo
        if self.bottom_percent > 0 and not colision:
            alcada_bottom = (self.bottom_percent / 100) * SCREEN_HEIGHT
            y_bottom = SCREEN_HEIGHT - alcada_bottom
            if (bird_x + bird_w > self.x and bird_x < self.x + PIPE_WIDTH and
                bird_y + bird_h > y_bottom):
                colision = True
        
        return colision