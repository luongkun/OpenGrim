#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float time;
    vec4 firstColor;
    vec4 secondColor;
    int colorMode;
    int glowQuality;
    float glowRadius;
    float glowAlphaMult;
    int glowThinOutline;
    float fillAlphaMult;
    vec2 halfTexelSize;
    float saturation;
    float brightness;
} _18;

uniform sampler2D Sampler0;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

vec3 _12(vec2 _11)
{
    return mix(_18.firstColor.xyz, _18.secondColor.xyz, vec3((sin((distance(vec2(0.0), _11) - (_18.time * 60.0)) / 60.0) * 0.5) + 0.5));
}

void main()
{
    vec4 _49 = texture(Sampler0, texCoord);
    vec4 _59 = _18.firstColor;
    switch (_18.colorMode)
    {
        case 0:
        {
            _59 = _18.firstColor;
            break;
        }
        case 1:
        {
            vec3 _75 = vec3(-0.0, -1.57079994678497314453125, -3.1415998935699462890625);
            float _81 = (texCoord.x + texCoord.y) * 0.5;
            float _92 = (_81 * 10.0) + _18.time;
            vec3 _99 = vec3(0.5) + (cos(vec3(_92) + _75) * (0.5 * (-sin(_92))));
            vec3 _112 = vec3(dot(_99, vec3(0.2989999949932098388671875, 0.58700001239776611328125, 0.114000000059604644775390625)));
            _99 = mix(_112, _99, vec3(_18.saturation));
            _59 = vec4(_99 * _18.brightness, 1.0);
            break;
        }
        case 2:
        {
            vec2 _140 = gl_FragCoord.xy;
            _59 = vec4(_12(_140), 1.0);
            break;
        }
        case 3:
        {
            vec2 _152 = vec2(0.0, gl_FragCoord.y);
            _59 = vec4(_12(_152), 1.0);
            break;
        }
    }
    float _160 = 0.0;
    bool _165 = _18.glowThinOutline == 1;
    bool _172;
    if (_165)
    {
        _172 = _49.w == 0.0;
    }
    else
    {
        _172 = _165;
    }
    if (_172)
    {
        for (int _176 = -1; _176 <= 1; _176++)
        {
            for (int _185 = -1; _185 <= 1; _185++)
            {
                if ((_176 != 0) || (_185 != 0))
                {
                    vec4 _200 = texture(Sampler0, texCoord + (vec2(float(_176), float(_185)) * _18.halfTexelSize));
                    if (_200.w != 0.0)
                    {
                        fragColor = vec4(_59.xyz, 1.0);
                        return;
                    }
                }
            }
        }
    }
    float _233 = 0.0;
    float _234 = 0.0;
    int _235 = _18.glowQuality * int(_18.glowRadius);
    int _244 = int((_18.glowRadius * _18.glowRadius) + _18.glowRadius);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(_235), 0.0) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(-_235), 0.0) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(0.0, float(_235)) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(0.0, float(-_235)) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(_235), float(_235)) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(_235), float(-_235)) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(-_235), float(_235)) * _18.halfTexelSize)).w);
    _234 += sign(texture(Sampler0, texCoord + (vec2(float(-_235), float(-_235)) * _18.halfTexelSize)).w);
    if ((_18.glowRadius > 2.0) && (_234 == 0.0))
    {
        if (_49.w != 0.0)
        {
            fragColor = vec4(_59.xyz, _59.w * _18.fillAlphaMult);
            return;
        }
        else
        {
            discard;
        }
    }
    int _411 = -_235;
    for (int _409 = _411; _409 <= _235; _409 += _18.glowQuality)
    {
        int _422 = -_235;
        for (int _420 = _422; _420 <= _235; _420 += _18.glowQuality)
        {
            bool _434 = abs(_409) == _235;
            bool _441;
            if (_434)
            {
                _441 = abs(_420) == _235;
            }
            else
            {
                _441 = _434;
            }
            bool _452;
            if (!_441)
            {
                _452 = (abs(_409) == _235) && (_420 == 0);
            }
            else
            {
                _452 = _441;
            }
            bool _465;
            if (!_452)
            {
                bool _457 = _409 == 0;
                bool _464;
                if (_457)
                {
                    _464 = abs(_420) == _235;
                }
                else
                {
                    _464 = _457;
                }
                _465 = _464;
            }
            else
            {
                _465 = _452;
            }
            bool _474;
            if (!_465)
            {
                _474 = (_409 == 0) && (_420 == 0);
            }
            else
            {
                _474 = _465;
            }
            if (_474)
            {
                continue;
            }
            vec4 _478 = texture(Sampler0, texCoord + (vec2(float(_409), float(_420)) * _18.halfTexelSize));
            if (_478.w != 0.0)
            {
                _234 += 1.0;
            }
            _233 += 1.0;
        }
    }
    _160 = _234 / (float(_244) * 4.0);
    if (_49.w != 0.0)
    {
        _160 = max((1.0 - _160) * _18.glowAlphaMult, _59.w * _18.fillAlphaMult);
    }
    else
    {
        _160 *= _18.glowAlphaMult;
    }
    fragColor = vec4(_59.xyz, _160);
}

