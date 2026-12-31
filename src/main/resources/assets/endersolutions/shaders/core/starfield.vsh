#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;

layout(location = 0) out vec3 fPos;
layout(location = 1) out float fTime;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);

    // Position is camera relative and world aligned, the ray from the fragment to the camera is therefore already
    // in "world" orientation (the old shader needed to rotate it back by the players yaw / pitch).
    fPos = Position;
    // The render time (in ticks) is passed in through the first UV channel.
    fTime = UV0.x;
}
