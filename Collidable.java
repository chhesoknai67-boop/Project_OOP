public interface Collidable {
    AABB bounds();
    void onCollide(World world);
}
