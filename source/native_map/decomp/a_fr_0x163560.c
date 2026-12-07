void __fastcall sub_46EF35C53560(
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
  __int64 v64; // rdi
  __int64 v65; // rsi
  void *v66; // [rsp+6A8h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x968], 0, 904);
      v66 = &unk_46EF43E2F340;
      a5 = &unk_46EF43E3E9D0;
      a6 = sub_46EF38AE3C20;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E3E9D0;
      a9 = sub_46EF38AE53F0;
      a10 = &unk_46EF43E2EDE8;
      a11 = &unk_46EF43E2F337;
      a12 = sub_46EF38AE6B60;
      a13 = &unk_46EF43E2E56C;
      a14 = &unk_46EF43E3E9E7;
      a15 = sub_46EF38AE6C60;
      a16 = &unk_46EF43E2EDFF;
      a17 = &unk_46EF43E35952;
      a18 = sub_46EF38AE6D60;
      a19 = &unk_46EF43E2E242;
      a20 = &unk_46EF43E2F350;
      a21 = sub_46EF38AE6E60;
      a22 = &unk_46EF43E2E612;
      a23 = &unk_46EF43E2F337;
      a24 = sub_46EF38AE6F60;
      a25 = &unk_46EF43E2EFFB;
      a26 = &unk_46EF43E2F337;
      a27 = sub_46EF38AE7060;
      a28 = &unk_46EF43E2F007;
      a29 = &unk_46EF43E2F337;
      a30 = sub_46EF38AE7160;
      a31 = &unk_46EF43E2F09F;
      a32 = &unk_46EF43E2F337;
      a33 = sub_46EF38AE7260;
      a34 = &unk_46EF43E2E81E;
      a35 = &unk_46EF43E2F350;
      a36 = sub_46EF38AE7360;
      a37 = &unk_46EF43E2EDEE;
      a38 = &unk_46EF43E2F350;
      a39 = sub_46EF38AE7460;
      a40 = &unk_46EF43E2E85E;
      a41 = &unk_46EF43E2F350;
      a42 = sub_46EF38AE7560;
      a43 = &unk_46EF43E2F33E;
      a44 = &unk_46EF43E2F350;
      a45 = sub_46EF38AE7660;
      a46 = &unk_46EF43E2F2B4;
      a47 = &unk_46EF43E2F350;
      a48 = sub_46EF38AE7960;
      a49 = &unk_46EF43E2E58D;
      a50 = &unk_46EF43E2F350;
      a51 = sub_46EF38AE7760;
      a52 = &unk_46EF43E2E56A;
      a53 = &unk_46EF43E2F350;
      a54 = sub_46EF38AE7860;
      a55 = &unk_46EF43E2E58B;
      a56 = &unk_46EF43E2F350;
      a57 = sub_46EF38AE7A60;
      a58 = &unk_46EF43E2E8F7;
      a59 = &unk_46EF43E2F350;
      a60 = sub_46EF38AE7B60;
      a61 = &unk_46EF43E2EDD2;
      a62 = &unk_46EF43E2F350;
      a63 = sub_46EF38AE8260;
      a64 = &unk_46EF43E2F10D;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E2F350;
      STACK[0x898] = (unsigned __int64)sub_46EF38AE7C60;
      STACK[0x8A0] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0x8A8] = (unsigned __int64)&unk_46EF43E3E9F0;
      STACK[0x8B0] = (unsigned __int64)sub_46EF38AE7D60;
      STACK[0x8B8] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF43E3E9FB;
      STACK[0x8C8] = (unsigned __int64)sub_46EF38AE7E60;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0x8D8] = (unsigned __int64)&unk_46EF43E3EA0A;
      STACK[0x8E0] = (unsigned __int64)sub_46EF38AE7F60;
      STACK[0x8E8] = (unsigned __int64)&unk_46EF43E2EDEE;
      STACK[0x8F0] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x8F8] = (unsigned __int64)sub_46EF38AE8060;
      STACK[0x900] = (unsigned __int64)&unk_46EF43E2EDEA;
      STACK[0x908] = (unsigned __int64)&unk_46EF43E3E9F0;
      STACK[0x910] = (unsigned __int64)sub_46EF38AE8160;
      STACK[0x918] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E3E9F0;
      STACK[0x928] = (unsigned __int64)sub_46EF38AE8360;
      STACK[0x930] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E3E9F0;
      STACK[0x940] = (unsigned __int64)sub_46EF38B31090;
      STACK[0x948] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E3E9F0;
      STACK[0x958] = (unsigned __int64)sub_46EF38AE8460;
      STACK[0x960] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x970] = (unsigned __int64)sub_46EF38AE8560;
      STACK[0x978] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x988] = (unsigned __int64)sub_46EF38AE8660;
      STACK[0x990] = (unsigned __int64)&unk_46EF43E2E8A2;
      STACK[0x998] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x9A0] = (unsigned __int64)sub_46EF38AE8760;
      STACK[0x9A8] = (unsigned __int64)&unk_46EF43E2F344;
      STACK[0x9B0] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x9B8] = (unsigned __int64)sub_46EF38AE8860;
      STACK[0x9C0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x9C8] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x9D0] = (unsigned __int64)sub_46EF38AE8960;
      STACK[0x9D8] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0x9E0] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0x9E8] = (unsigned __int64)sub_46EF38AE8A60;
      STACK[0x9F0] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x9F8] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0xA00] = (unsigned __int64)sub_46EF38B075B0;
      STACK[0xA08] = (unsigned __int64)&unk_46EF43E2E75B;
      STACK[0xA10] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0xA18] = (unsigned __int64)sub_46EF38AE8B60;
      STACK[0xA20] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0xA28] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0xA30] = (unsigned __int64)sub_46EF38AE8C60;
      STACK[0xA38] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0xA40] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0xA48] = (unsigned __int64)sub_46EF38AE8D60;
      STACK[0xA50] = (unsigned __int64)&unk_46EF43E2E1FF;
      STACK[0xA58] = (unsigned __int64)&unk_46EF43E3EA20;
      STACK[0xA60] = (unsigned __int64)sub_46EF38AE8E60;
      STACK[0xA68] = (unsigned __int64)&unk_46EF43E2EF7E;
      STACK[0xA70] = (unsigned __int64)&unk_46EF43E2EF90;
      STACK[0xA78] = (unsigned __int64)sub_46EF38AE8F60;
      STACK[0xA80] = (unsigned __int64)&unk_46EF43E2EDFF;
      STACK[0xA88] = (unsigned __int64)&unk_46EF43E2EF90;
      STACK[0xA90] = (unsigned __int64)sub_46EF38B076B0;
      STACK[0xA98] = (unsigned __int64)&unk_46EF43E2EF75;
      STACK[0xAA0] = (unsigned __int64)&unk_46EF43E2E713;
      STACK[0xAA8] = (unsigned __int64)sub_46EF38B07710;
      STACK[0xAB0] = (unsigned __int64)&unk_46EF43E2EF48;
      STACK[0xAB8] = (unsigned __int64)&unk_46EF43E2EF60;
      STACK[0xAC0] = (unsigned __int64)sub_46EF38B31190;
      STACK[0xAC8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xAD0] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0xAD8] = (unsigned __int64)&unk_46EF38B3E150;
      STACK[0xAE0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xAE8] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0xAF0] = (unsigned __int64)sub_46EF38B3E160;
      STACK[0xAF8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xB00] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0xB08] = (unsigned __int64)sub_46EF38B3EA50;
      STACK[0xB10] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xB18] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0xB20] = (unsigned __int64)sub_46EF38B40780;
      STACK[0xB28] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xB30] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0xB38] = (unsigned __int64)sub_46EF38B40880;
      STACK[0xB40] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xB48] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xB50] = (unsigned __int64)sub_46EF38B413C0;
      STACK[0xB58] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xB60] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0xB68] = (unsigned __int64)sub_46EF38B42570;
      STACK[0xB70] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xB78] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0xB80] = (unsigned __int64)sub_46EF38B44850;
      STACK[0xB88] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xB90] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0xB98] = (unsigned __int64)sub_46EF38B44920;
      STACK[0xBA0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xBA8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xBB0] = (unsigned __int64)sub_46EF38B45520;
      STACK[0xBB8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xBC0] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0xBC8] = (unsigned __int64)sub_46EF38B46790;
      STACK[0xBD0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xBD8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xBE0] = (unsigned __int64)sub_46EF38B47650;
      STACK[0xBE8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xBF0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0xBF8] = (unsigned __int64)sub_46EF38B49480;
      STACK[0xC00] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC08] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xC10] = (unsigned __int64)sub_46EF38B49C60;
      STACK[0xC18] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xC20] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xC28] = (unsigned __int64)sub_46EF38B4A0E0;
      STACK[0xC30] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xC38] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xC40] = (unsigned __int64)sub_46EF38B4A4C0;
      STACK[0xC48] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC50] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xC58] = (unsigned __int64)sub_46EF38B4C4A0;
      STACK[0xC60] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xC68] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xC70] = (unsigned __int64)sub_46EF38B4CC20;
      STACK[0xC78] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xC80] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xC88] = (unsigned __int64)sub_46EF38B4D080;
      STACK[0xC90] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC98] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xCA0] = (unsigned __int64)sub_46EF38B505A0;
      STACK[0xCA8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xCB0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xCB8] = (unsigned __int64)sub_46EF38B523C0;
      STACK[0xCC0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xCC8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xCD0] = (unsigned __int64)sub_46EF38B52A40;
      STACK[0xCD8] = (unsigned __int64)&unk_46EF43E3EA40;
      STACK[0xCE0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xCE8] = (unsigned __int64)sub_46EF38B53BF0;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 67) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
