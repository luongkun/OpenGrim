__int64 *__fastcall sub_46EF35C5E3F0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        void *a42,
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+328h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5E8] = 0;
      v67 = &unk_46EF43E2E711;
      a5 = &unk_46EF43E323B9;
      a6 = sub_46EF39DF1350;
      a7 = &unk_46EF43E2E717;
      a8 = &unk_46EF43E2E210;
      a9 = sub_46EF39E00AF0;
      a10 = &unk_46EF43E2E589;
      a11 = &unk_46EF43E32410;
      a12 = sub_46EF39E00C10;
      a13 = &unk_46EF43E2F344;
      a14 = &unk_46EF43E2E570;
      a15 = sub_46EF39E05800;
      a16 = &unk_46EF43E2F10D;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF39E0C3E0;
      a19 = &unk_46EF43E2E58B;
      a20 = &unk_46EF43E3FA02;
      a21 = sub_46EF39E111A0;
      a22 = &unk_46EF43E2F09F;
      a23 = &unk_46EF43E3E750;
      a24 = sub_46EF39E138F0;
      a25 = &unk_46EF43E2EDEA;
      a26 = &unk_46EF43E3E750;
      a27 = sub_46EF39E15E60;
      a28 = &unk_46EF43E2E64C;
      a29 = &unk_46EF43E368B0;
      a30 = sub_46EF39E222C0;
      a31 = &unk_46EF43E3FA10;
      a32 = &unk_46EF43E3FA27;
      a33 = sub_46EF39E244C0;
      a34 = &unk_46EF43E3FA40;
      a35 = &unk_46EF43E3FA60;
      a36 = sub_46EF39E25A40;
      a37 = &unk_46EF43E3FA90;
      a38 = &unk_46EF43E3FAAC;
      a39 = sub_46EF39E26600;
      a40 = &unk_46EF43E2E2C0;
      a41 = &unk_46EF43E2E229;
      a42 = &unk_46EF39E27380;
      a43 = &unk_46EF43E2E354;
      a44 = &unk_46EF43E2E591;
      a45 = sub_46EF39E27390;
      a46 = &unk_46EF43E2E2C0;
      a47 = &unk_46EF43E2E597;
      a48 = sub_46EF39E29670;
      a49 = &unk_46EF43E2E354;
      a50 = &unk_46EF43E2E5A0;
      a51 = sub_46EF39E29770;
      a52 = &unk_46EF43E2E354;
      a53 = &unk_46EF43E2E4C0;
      a54 = sub_46EF39E2A370;
      a55 = &unk_46EF43E2EDEE;
      a56 = &unk_46EF43E2E238;
      a57 = sub_46EF39E2B5E0;
      a58 = &unk_46EF43E2E587;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF39E2C4A0;
      a61 = &unk_46EF43E2E75B;
      a62 = &unk_46EF43E2E250;
      a63 = sub_46EF39E32CC0;
      a64 = &unk_46EF43E2F344;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x518] = (unsigned __int64)sub_46EF39E334A0;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x530] = (unsigned __int64)sub_46EF39E33920;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x548] = (unsigned __int64)sub_46EF39E33D00;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2F344;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x560] = (unsigned __int64)sub_46EF39E35CE0;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x578] = (unsigned __int64)sub_46EF39E36460;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2F09F;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x590] = (unsigned __int64)sub_46EF39E368C0;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5A8] = (unsigned __int64)sub_46EF39E39DE0;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5C0] = (unsigned __int64)sub_46EF39E3BC00;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2F344;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF39E3C280;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E3FAC0;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5F0] = (unsigned __int64)sub_46EF39E3D430;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            30);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
