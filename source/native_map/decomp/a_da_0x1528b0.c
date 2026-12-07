__int64 *__fastcall sub_46EF35C428B0(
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
        __int64 (__fastcall *a42)(),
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
        void *a60,
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+3B8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x678] = 0;
      *(_OWORD *)&STACK[0x688] = 0;
      *(_OWORD *)&STACK[0x698] = 0;
      *(_OWORD *)&STACK[0x6A8] = 0;
      *(_OWORD *)&STACK[0x6B8] = 0;
      *(_OWORD *)&STACK[0x6C8] = 0;
      *(_OWORD *)&STACK[0x6D8] = 0;
      *(_OWORD *)&STACK[0x6E8] = 0;
      *(_OWORD *)&STACK[0x6F8] = 0;
      *(_OWORD *)&STACK[0x708] = 0;
      v67 = &unk_46EF43E2F344;
      a5 = &unk_46EF43E2E564;
      a6 = sub_46EF37E82E90;
      a7 = &unk_46EF43E2E354;
      a8 = &unk_46EF43E2F337;
      a9 = sub_46EF37E817F0;
      a10 = &unk_46EF43E2F09F;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF37E843F0;
      a13 = &unk_46EF43E2EDEC;
      a14 = &unk_46EF43E3B8D0;
      a15 = sub_46EF37E84EF0;
      a16 = &unk_46EF43E2E978;
      a17 = &unk_46EF43E3B8D0;
      a18 = sub_46EF37E865C0;
      a19 = &unk_46EF43E2EDEC;
      a20 = &unk_46EF43E3B8E7;
      a21 = sub_46EF37E872A0;
      a22 = &unk_46EF43E2E354;
      a23 = &unk_46EF43E3B8F0;
      a24 = sub_46EF37E87F80;
      a25 = &unk_46EF43E2EDFF;
      a26 = &unk_46EF43E3B910;
      a27 = sub_46EF37E8A300;
      a28 = &unk_46EF43E2E56C;
      a29 = &unk_46EF43E3B960;
      a30 = sub_46EF37E89660;
      a31 = &unk_46EF43E2E58D;
      a32 = &unk_46EF43E3B980;
      a33 = sub_46EF37E8BAC0;
      a34 = &unk_46EF43E2E589;
      a35 = &unk_46EF43E3B9A0;
      a36 = sub_46EF37E8CA20;
      a37 = &unk_46EF43E2F344;
      a38 = &unk_46EF43E3B9B7;
      a39 = sub_46EF37E8DF60;
      a40 = &unk_46EF43E2EDEA;
      a41 = &unk_46EF43E3B9BE;
      a42 = sub_46EF37E8EC90;
      a43 = &unk_46EF43E2F38B;
      a44 = &unk_46EF43E32410;
      a45 = sub_46EF37E8FDE0;
      a46 = &unk_46EF43E2E587;
      a47 = &unk_46EF43E2E23E;
      a48 = sub_46EF37E90990;
      a49 = &unk_46EF43E2EDEE;
      a50 = &unk_46EF43E3B9C9;
      a51 = sub_46EF37E91410;
      a52 = &unk_46EF43E2E85E;
      a53 = &unk_46EF43E3AEDC;
      a54 = sub_46EF37E92A90;
      a55 = &unk_46EF43E2F3A1;
      a56 = &unk_46EF43E3AEE2;
      a57 = sub_46EF37E93700;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E229;
      a60 = &unk_46EF37E946A0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E591;
      a63 = sub_46EF37E946B0;
      a64 = &unk_46EF43E2E227;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x5A8] = (unsigned __int64)sub_46EF37E96990;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x5C0] = (unsigned __int64)sub_46EF37E96A90;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF37E97690;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x5F0] = (unsigned __int64)sub_46EF37E98900;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x608] = (unsigned __int64)sub_46EF37E997C0;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x620] = (unsigned __int64)sub_46EF37E9F020;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x638] = (unsigned __int64)sub_46EF37E9F800;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x650] = (unsigned __int64)sub_46EF37E9FC80;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x668] = (unsigned __int64)sub_46EF37EA0060;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x680] = (unsigned __int64)sub_46EF37EA2040;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x698] = (unsigned __int64)sub_46EF37EA27C0;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x6B0] = (unsigned __int64)sub_46EF37EA2C20;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x6C8] = (unsigned __int64)sub_46EF37EA6140;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x6E0] = (unsigned __int64)sub_46EF37EA7F50;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x6F8] = (unsigned __int64)sub_46EF37EA85D0;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E3B9D0;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x710] = (unsigned __int64)sub_46EF37EA9780;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            36);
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
