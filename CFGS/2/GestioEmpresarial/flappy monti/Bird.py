from GameObject import GameObject

class Bird(GameObject):
    def __init__(self, x, y):
        super().__init__(x, y, 30, 30, (255, 255, 0))  # Groc
        self.vel = 0
        self.gravetat = 1
    
    def jump(self):
        self.vel = -15
    
    def update(self):
        self.vel += self.gravetat
        self.y += self.vel
    