__int64 *__fastcall sub_46EF35C88C10(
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
      v67 = &unk_46EF43E2F340;
      a5 = &unk_46EF43E37FE2;
      a6 = sub_46EF3EFA0330;
      a7 = &unk_46EF43E2EDD2;
      a8 = &unk_46EF43E44692;
      a9 = sub_46EF3EFA0430;
      a10 = &unk_46EF43E2EDEE;
      a11 = &unk_46EF43E4469B;
      a12 = sub_46EF3EFA0530;
      a13 = &unk_46EF43E2F4EC;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF3EFA0630;
      a16 = &unk_46EF43E2E717;
      a17 = &unk_46EF43E3CB80;
      a18 = sub_46EF3EFA0890;
      a19 = &unk_46EF43E2E58F;
      a20 = &unk_46EF43E446B0;
      a21 = sub_46EF3EFA3570;
      a22 = &unk_46EF43E2F10D;
      a23 = &unk_46EF43E2E23E;
      a24 = sub_46EF3EFA3B60;
      a25 = &unk_46EF43E2E737;
      a26 = &unk_46EF43E35C8F;
      a27 = sub_46EF3EFA3E80;
      a28 = &unk_46EF43E2E999;
      a29 = &unk_46EF43E446C0;
      a30 = sub_46EF3EFA5FD0;
      a31 = &unk_46EF43E2E56E;
      a32 = &unk_46EF43E446CA;
      a33 = sub_46EF3EFA80E0;
      a34 = &unk_46EF43E2E64C;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF3EFAA200;
      a37 = &unk_46EF43E2E719;
      a38 = &unk_46EF43E2E23E;
      a39 = sub_46EF3EFAC130;
      a40 = &unk_46EF43E2E56C;
      a41 = &unk_46EF43E2E564;
      a42 = sub_46EF3EFACBB0;
      a43 = &unk_46EF43E2EDD2;
      a44 = &unk_46EF43E323B9;
      a45 = sub_46EF3EFACCB0;
      a46 = &unk_46EF43E2E612;
      a47 = &unk_46EF43E446D4;
      a48 = sub_46EF3EFBD290;
      a49 = &unk_46EF43E2F342;
      a50 = &unk_46EF43E314C6;
      a51 = sub_46EF3EFBF180;
      a52 = &unk_46EF43E2E58F;
      a53 = &unk_46EF43E2EDDE;
      a54 = sub_46EF3EFBF2A0;
      a55 = &unk_46EF43E2E999;
      a56 = &unk_46EF43E30C20;
      a57 = sub_46EF3EFBF3C0;
      a58 = &unk_46EF43E446DE;
      a59 = &unk_46EF43E446F0;
      a60 = sub_46EF3EFCB560;
      a61 = &unk_46EF43E41020;
      a62 = &unk_46EF43E44730;
      a63 = sub_46EF3EFCC540;
      a64 = &unk_46EF43E2E227;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF3EFCC5F0;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x5E0] = (unsigned __int64)sub_46EF3EFCC600;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x5F8] = (unsigned __int64)sub_46EF3EFCE8E0;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x610] = (unsigned __int64)sub_46EF3EFCE9E0;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x628] = (unsigned __int64)sub_46EF3EFCF5E0;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x640] = (unsigned __int64)sub_46EF3EFD0850;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x658] = (unsigned __int64)sub_46EF3EFD1710;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x670] = (unsigned __int64)sub_46EF3EFD73D0;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x688] = (unsigned __int64)sub_46EF3EFD7BB0;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6A0] = (unsigned __int64)sub_46EF3EFD8030;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6B8] = (unsigned __int64)sub_46EF3EFD8410;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6D0] = (unsigned __int64)sub_46EF3EFDA3F0;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6E8] = (unsigned __int64)sub_46EF3EFDAB70;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x700] = (unsigned __int64)sub_46EF3EFDAFD0;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x718] = (unsigned __int64)sub_46EF3EFDE4F0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x730] = (unsigned __int64)sub_46EF3EFE0310;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x748] = (unsigned __int64)sub_46EF3EFE0990;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E44750;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x760] = (unsigned __int64)sub_46EF3EFE1B40;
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
