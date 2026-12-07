__int64 *__fastcall sub_46EF35C7E0D0(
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
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+3D8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x698] = 0;
      *(_OWORD *)&STACK[0x6A8] = 0;
      *(_OWORD *)&STACK[0x6B8] = 0;
      *(_OWORD *)&STACK[0x6C8] = 0;
      *(_OWORD *)&STACK[0x6D8] = 0;
      *(_OWORD *)&STACK[0x6E8] = 0;
      *(_OWORD *)&STACK[0x6F8] = 0;
      *(_OWORD *)&STACK[0x708] = 0;
      *(_OWORD *)&STACK[0x718] = 0;
      *(_OWORD *)&STACK[0x728] = 0;
      *(_OWORD *)&STACK[0x738] = 0;
      *(_OWORD *)&STACK[0x748] = 0;
      *(_OWORD *)&STACK[0x758] = 0;
      v67 = &unk_46EF43E2E719;
      a5 = &unk_46EF43E42EA0;
      a6 = sub_46EF3BA12780;
      a7 = &unk_46EF43E2E8D8;
      a8 = &unk_46EF43E42ED0;
      a9 = sub_46EF3BA143B0;
      a10 = &unk_46EF43E2EDEE;
      a11 = &unk_46EF43E42F00;
      a12 = sub_46EF3BA14570;
      a13 = &unk_46EF43E2E8D8;
      a14 = &unk_46EF43E42F40;
      a15 = sub_46EF3BA16430;
      a16 = &unk_46EF43E2F10D;
      a17 = &unk_46EF43E42F70;
      a18 = sub_46EF3BA182E0;
      a19 = &unk_46EF43E2EDEA;
      a20 = &unk_46EF43E42F70;
      a21 = sub_46EF3BA1B5B0;
      a22 = &unk_46EF43E2EDEE;
      a23 = &unk_46EF43E42F90;
      a24 = sub_46EF3BA1F560;
      a25 = &unk_46EF43E2E8D8;
      a26 = &unk_46EF43E42F90;
      a27 = sub_46EF3BA20040;
      a28 = &unk_46EF43E2E719;
      a29 = &unk_46EF43E42FB0;
      a30 = sub_46EF3BA20A00;
      a31 = &unk_46EF43E2F007;
      a32 = &unk_46EF43E42FE0;
      a33 = sub_46EF3BA21590;
      a34 = &unk_46EF43E2EDD2;
      a35 = &unk_46EF43E43010;
      a36 = sub_46EF3BA22150;
      a37 = &unk_46EF43E2E85E;
      a38 = &unk_46EF43E43030;
      a39 = sub_46EF3BA22BD0;
      a40 = &unk_46EF43E2E58F;
      a41 = &unk_46EF43E43050;
      a42 = sub_46EF3BA22C90;
      a43 = &unk_46EF43E2EDFF;
      a44 = &unk_46EF43E43070;
      a45 = sub_46EF3BA23790;
      a46 = &unk_46EF43E2E717;
      a47 = &unk_46EF43E43090;
      a48 = sub_46EF3BA23850;
      a49 = &unk_46EF43E2EDEC;
      a50 = &unk_46EF43E430B0;
      a51 = sub_46EF3BA24350;
      a52 = &unk_46EF43E2F38B;
      a53 = &unk_46EF43E430D0;
      a54 = sub_46EF3BA24E10;
      a55 = &unk_46EF43E2E612;
      a56 = &unk_46EF43E43100;
      a57 = sub_46EF3BA251C0;
      a58 = &unk_46EF43E2E587;
      a59 = &unk_46EF43E43130;
      a60 = sub_46EF3BA252D0;
      a61 = &unk_46EF43E2E1FF;
      a62 = &unk_46EF43E43160;
      a63 = sub_46EF3BA271C0;
      a64 = &unk_46EF43E2F3A1;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E431A0;
      STACK[0x5C8] = (unsigned __int64)sub_46EF3BA27340;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2F38B;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E431F0;
      STACK[0x5E0] = (unsigned __int64)sub_46EF3BA2AA30;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E43210;
      STACK[0x5F8] = (unsigned __int64)sub_46EF3BA2C380;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E8A2;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E431F0;
      STACK[0x610] = (unsigned __int64)sub_46EF3BA2F600;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E31B80;
      STACK[0x628] = (unsigned __int64)&unk_46EF3BA30E00;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x640] = (unsigned __int64)sub_46EF3BA30E10;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x658] = (unsigned __int64)sub_46EF3BA31CD0;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x670] = (unsigned __int64)sub_46EF3BA338D0;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x688] = (unsigned __int64)sub_46EF3BA340B0;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6A0] = (unsigned __int64)sub_46EF3BA34530;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6B8] = (unsigned __int64)sub_46EF3BA34910;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6D0] = (unsigned __int64)sub_46EF3BA368F0;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6E8] = (unsigned __int64)sub_46EF3BA37070;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x700] = (unsigned __int64)sub_46EF3BA374D0;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x718] = (unsigned __int64)sub_46EF3BA3A9F0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x730] = (unsigned __int64)sub_46EF3BA3C800;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x748] = (unsigned __int64)sub_46EF3BA3CE80;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E43220;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x760] = (unsigned __int64)sub_46EF3BA3E030;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            38);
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
