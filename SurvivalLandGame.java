package com.survivalland;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g3d.*;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.utils.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

/** Starter 3D island scene and mode-selection prototype for SURVIVAL LAND. */
public class SurvivalLandGame extends ApplicationAdapter {
    private PerspectiveCamera camera;
    private ModelBatch batch;
    private Environment environment;
    private ModelBuilder builder;
    private Model islandModel, waterModel, treeModel, rockModel, playerModel;
    private ModelInstance island, water, player;
    private final java.util.ArrayList<ModelInstance> scenery = new java.util.ArrayList<>();
    private BitmapFont font;
    private ShapeRenderer shapes;
    private String screen = "menu";
    private String status = "Choose a game mode";
    private float time;
    private float moveX, moveZ;

    @Override public void create() {
        batch = new ModelBatch();
        builder = new ModelBuilder();
        font = new BitmapFont();
        shapes = new ShapeRenderer();
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(0, 9, 15);
        camera.lookAt(0, 0, 0);
        camera.near = 0.1f; camera.far = 180f; camera.update();

        environment = new Environment();
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, .72f, .72f, .78f, 1f));
        environment.add(new com.badlogic.gdx.graphics.g3d.environment.DirectionalLight().set(1f, .95f, .85f, -1f, -2f, -1f));

        islandModel = builder.createCylinder(23, 1.3f, 23, 32,
            new Material(ColorAttribute.createDiffuse(new Color(.20f,.48f,.22f,1))),
            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        island = new ModelInstance(islandModel); island.transform.setToTranslation(0,-.8f,0);
        waterModel = builder.createBox(100,.18f,100,
            new Material(ColorAttribute.createDiffuse(new Color(.06f,.34f,.58f,1))),
            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        water = new ModelInstance(waterModel); water.transform.setToTranslation(0,-1.65f,0);
        treeModel = builder.createCone(1.2f,3.4f,1.2f,12,
            new Material(ColorAttribute.createDiffuse(new Color(.08f,.38f,.13f,1))),
            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        rockModel = builder.createSphere(1.3f,.8f,1.1f,12,8,
            new Material(ColorAttribute.createDiffuse(new Color(.38f,.40f,.42f,1))),
            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        playerModel = builder.createCapsule(.55f,1.6f,8,
            new Material(ColorAttribute.createDiffuse(new Color(.88f,.68f,.42f,1))),
            VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal);
        player = new ModelInstance(playerModel); player.transform.setToTranslation(0,.3f,4);
        addTree(-5, -3); addTree(5,-4); addTree(-7,4); addTree(7,3); addTree(0,-7);
        addRock(-3,5); addRock(4,6); addRock(2,-2);
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override public boolean touchDown(int x,int y,int pointer,int button) {
                float nx = x / (float)Gdx.graphics.getWidth();
                float ny = y / (float)Gdx.graphics.getHeight();
                if (screen.equals("menu")) {
                    if (ny > .35f && ny < .62f) { screen = "offline"; status = "Offline survival started"; }
                    else if (ny >= .62f) { screen = "multi"; status = "Multiplayer: public or private rooms (20 max)"; }
                } else if (screen.equals("multi")) {
                    status = nx < .5f ? "Public room list is a backend integration point" : "Private room code is a backend integration point";
                } else {
                    if (ny > .65f) moveZ = -1;
                    else if (ny < .35f) moveZ = 1;
                    else if (nx < .5f) moveX = -1; else moveX = 1;
                }
                return true;
            }
            @Override public boolean touchUp(int x,int y,int pointer,int button) { moveX=0; moveZ=0; return true; }
            @Override public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.ESCAPE || keycode == Input.Keys.BACK) { screen="menu"; status="Choose a game mode"; return true; }
                return false;
            }
        });
    }
    private void addTree(float x,float z) {
        ModelInstance t = new ModelInstance(treeModel); t.transform.setToTranslation(x,.8f,z); scenery.add(t);
    }
    private void addRock(float x,float z) {
        ModelInstance r = new ModelInstance(rockModel); r.transform.setToTranslation(x,-.05f,z); scenery.add(r);
    }
    @Override public void render() {
        float dt = Math.min(Gdx.graphics.getDeltaTime(), .05f); time += dt;
        if (screen.equals("offline")) {
            player.transform.translate(moveX*dt*4,0,moveZ*dt*4);
            Vector3 p = new Vector3(); player.transform.getTranslation(p);
            camera.position.set(p.x, p.y+8, p.z+12); camera.lookAt(p.x,p.y,p.z); camera.update();
        }
        ScreenUtils.clear(.38f,.68f,.84f,1);
        batch.begin(camera);
        batch.render(water,environment); batch.render(island,environment);
        for (ModelInstance item: scenery) batch.render(item,environment);
        batch.render(player,environment);
        batch.end();
        drawOverlay();
    }
    private void drawOverlay() {
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(0,0,0,.55f); shapes.rect(12, Gdx.graphics.getHeight()-88, Gdx.graphics.getWidth()-24, 74);
        if (screen.equals("menu")) {
            shapes.setColor(.10f,.42f,.20f,1); shapes.roundedRect(Gdx.graphics.getWidth()*.22f, Gdx.graphics.getHeight()*.43f, Gdx.graphics.getWidth()*.56f, 58, 12);
            shapes.setColor(.10f,.28f,.58f,1); shapes.roundedRect(Gdx.graphics.getWidth()*.22f, Gdx.graphics.getHeight()*.25f, Gdx.graphics.getWidth()*.56f, 58, 12);
        }
        shapes.end();
        com.badlogic.gdx.graphics.g2d.SpriteBatch sb = overlayBatch;
        sb.begin();
        font.setColor(Color.WHITE);
        font.getData().setScale(1.25f);
        font.draw(sb,"SURVIVAL LAND",24,Gdx.graphics.getHeight()-30);
        font.getData().setScale(.9f);
        font.draw(sb,status,24,Gdx.graphics.getHeight()-58);
        if (screen.equals("menu")) {
            font.draw(sb,"SURVIVAL OFFLINE",Gdx.graphics.getWidth()*.29f,Gdx.graphics.getHeight()*.43f+36);
            font.draw(sb,"MULTIPLAYER ONLINE",Gdx.graphics.getWidth()*.29f,Gdx.graphics.getHeight()*.25f+36);
            font.draw(sb,"Tap a mode to continue",24,30);
        } else if (screen.equals("multi")) {
            font.draw(sb,"PUBLIC ROOMS  |  PRIVATE ROOM CODE",24,35);
            font.draw(sb,"Room capacity: 20 players",24,62);
        } else {
            font.draw(sb,"Touch left/right and upper/lower screen to move",24,30);
            font.draw(sb,"HP 100   HUNGER 100   THIRST 100",24,58);
        }
        sb.end();
    }
    private com.badlogic.gdx.graphics.g2d.SpriteBatch overlayBatch = new com.badlogic.gdx.graphics.g2d.SpriteBatch();
    @Override public void dispose() {
        batch.dispose(); overlayBatch.dispose(); shapes.dispose(); font.dispose();
        islandModel.dispose(); waterModel.dispose(); treeModel.dispose(); rockModel.dispose(); playerModel.dispose();
    }
}
