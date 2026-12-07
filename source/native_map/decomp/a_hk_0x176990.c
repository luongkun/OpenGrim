void __fastcall sub_46EF35C66990(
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
  void *v66; // [rsp+778h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0xA38], 0, 1072);
      v66 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF3A20ABF0;
      a7 = &unk_46EF43E2F3F2;
      a8 = &unk_46EF43E3E56C;
      a9 = sub_46EF3A20BE10;
      a10 = &unk_46EF43E2F2B4;
      a11 = &unk_46EF43E323B9;
      a12 = sub_46EF3A2160C0;
      a13 = &unk_46EF43E2E6CD;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3A2796E0;
      a16 = &unk_46EF43E2F09F;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF3A27CB00;
      a19 = &unk_46EF43E2E85E;
      a20 = &unk_46EF43E333DC;
      a21 = sub_46EF3A27EE20;
      a22 = &unk_46EF43E2F09F;
      a23 = &unk_46EF43E408E2;
      a24 = sub_46EF3A287280;
      a25 = &unk_46EF43E2E58D;
      a26 = &unk_46EF43E2E570;
      a27 = sub_46EF3A29DC20;
      a28 = &unk_46EF43E2EDE8;
      a29 = &unk_46EF43E2E570;
      a30 = sub_46EF3A2AD500;
      a31 = &unk_46EF43E2F10D;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF3A2B5190;
      a34 = &unk_46EF43E2F4EC;
      a35 = &unk_46EF43E3BE50;
      a36 = sub_46EF3A2BF940;
      a37 = &unk_46EF43E2F10D;
      a38 = &unk_46EF43E3F9C0;
      a39 = sub_46EF3A2C9BA0;
      a40 = &unk_46EF43E2E612;
      a41 = &unk_46EF43E2E570;
      a42 = sub_46EF3A2D5FA0;
      a43 = &unk_46EF43E2E978;
      a44 = &unk_46EF43E346F7;
      a45 = sub_46EF3A2DD0A0;
      a46 = &unk_46EF43E2E589;
      a47 = &unk_46EF43E3E576;
      a48 = sub_46EF3A2DD1A0;
      a49 = &unk_46EF43E2E587;
      a50 = &unk_46EF43E3E576;
      a51 = sub_46EF3A2DD2A0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E3799B;
      a54 = sub_46EF3A2DD3A0;
      a55 = &unk_46EF43E2EFFB;
      a56 = &unk_46EF43E3E92C;
      a57 = sub_46EF3A2DD4A0;
      a58 = &unk_46EF43E2F09F;
      a59 = &unk_46EF43E3799B;
      a60 = sub_46EF3A2DD5A0;
      a61 = &unk_46EF43E2E8D8;
      a62 = &unk_46EF43E3E92C;
      a63 = sub_46EF3A2DD6A0;
      a64 = &unk_46EF43E2E587;
      STACK[0x960] = (unsigned __int64)&unk_46EF43E3E92C;
      STACK[0x968] = (unsigned __int64)sub_46EF3A2DD7A0;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0x978] = (unsigned __int64)&unk_46EF43E37D4C;
      STACK[0x980] = (unsigned __int64)sub_46EF3A2DD8A0;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x990] = (unsigned __int64)&unk_46EF43E3E92C;
      STACK[0x998] = (unsigned __int64)sub_46EF3A2DD9A0;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E58D;
      STACK[0x9A8] = (unsigned __int64)&unk_46EF43E408EC;
      STACK[0x9B0] = (unsigned __int64)sub_46EF3A2DDAA0;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x9C0] = (unsigned __int64)&unk_46EF43E3E935;
      STACK[0x9C8] = (unsigned __int64)sub_46EF3A2DDBA0;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E85E;
      STACK[0x9D8] = (unsigned __int64)&unk_46EF43E3799B;
      STACK[0x9E0] = (unsigned __int64)sub_46EF3A2DDCA0;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2F007;
      STACK[0x9F0] = (unsigned __int64)&unk_46EF43E346EE;
      STACK[0x9F8] = (unsigned __int64)sub_46EF3A2DDDA0;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0xA08] = (unsigned __int64)&unk_46EF43E3F52D;
      STACK[0xA10] = (unsigned __int64)sub_46EF3A2DDEA0;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0xA20] = (unsigned __int64)&unk_46EF43E346F7;
      STACK[0xA28] = (unsigned __int64)sub_46EF3A2DDFA0;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0xA38] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0xA40] = (unsigned __int64)sub_46EF3A2DE0A0;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E2F2B4;
      STACK[0xA50] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0xA58] = (unsigned __int64)sub_46EF3A2DE1A0;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0xA68] = (unsigned __int64)&unk_46EF43E3799B;
      STACK[0xA70] = (unsigned __int64)sub_46EF3A2DE2A0;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E64C;
      STACK[0xA80] = (unsigned __int64)&unk_46EF43E346F7;
      STACK[0xA88] = (unsigned __int64)sub_46EF3A2DE3A0;
      STACK[0xA90] = (unsigned __int64)&unk_46EF43E2E1FF;
      STACK[0xA98] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0xAA0] = (unsigned __int64)sub_46EF3A2DE4A0;
      STACK[0xAA8] = (unsigned __int64)&unk_46EF43E2E711;
      STACK[0xAB0] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0xAB8] = (unsigned __int64)sub_46EF3A2DE5A0;
      STACK[0xAC0] = (unsigned __int64)&unk_46EF43E2F09F;
      STACK[0xAC8] = (unsigned __int64)&unk_46EF43E37D4C;
      STACK[0xAD0] = (unsigned __int64)sub_46EF3A2DE6A0;
      STACK[0xAD8] = (unsigned __int64)&unk_46EF43E2F4EC;
      STACK[0xAE0] = (unsigned __int64)&unk_46EF43E3799B;
      STACK[0xAE8] = (unsigned __int64)sub_46EF3A2DE7A0;
      STACK[0xAF0] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0xAF8] = (unsigned __int64)&unk_46EF43E3E959;
      STACK[0xB00] = (unsigned __int64)sub_46EF3A2DE8A0;
      STACK[0xB08] = (unsigned __int64)&unk_46EF43E2E711;
      STACK[0xB10] = (unsigned __int64)&unk_46EF43E408F5;
      STACK[0xB18] = (unsigned __int64)sub_46EF3A2DE9A0;
      STACK[0xB20] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0xB28] = (unsigned __int64)&unk_46EF43E408FE;
      STACK[0xB30] = (unsigned __int64)sub_46EF3A2DEAA0;
      STACK[0xB38] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0xB40] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0xB48] = (unsigned __int64)sub_46EF3A2DEBA0;
      STACK[0xB50] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0xB58] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0xB60] = (unsigned __int64)sub_46EF3A2DECA0;
      STACK[0xB68] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0xB70] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0xB78] = (unsigned __int64)sub_46EF3A2DEDA0;
      STACK[0xB80] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0xB88] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0xB90] = (unsigned __int64)sub_46EF3A2DEEA0;
      STACK[0xB98] = (unsigned __int64)&unk_46EF43E2F38B;
      STACK[0xBA0] = (unsigned __int64)&unk_46EF43E3E591;
      STACK[0xBA8] = (unsigned __int64)sub_46EF3A2DEFA0;
      STACK[0xBB0] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0xBB8] = (unsigned __int64)&unk_46EF43E2FA91;
      STACK[0xBC0] = (unsigned __int64)sub_46EF3A2DF0A0;
      STACK[0xBC8] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0xBD0] = (unsigned __int64)&unk_46EF43E2FA91;
      STACK[0xBD8] = (unsigned __int64)sub_46EF3A2DF190;
      STACK[0xBE0] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0xBE8] = (unsigned __int64)&unk_46EF43E33D42;
      STACK[0xBF0] = (unsigned __int64)sub_46EF3A2DF290;
      STACK[0xBF8] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0xC00] = (unsigned __int64)&unk_46EF43E3412D;
      STACK[0xC08] = (unsigned __int64)sub_46EF3A2DF390;
      STACK[0xC10] = (unsigned __int64)&unk_46EF43E32400;
      STACK[0xC18] = (unsigned __int64)&unk_46EF43E40907;
      STACK[0xC20] = (unsigned __int64)sub_46EF3A2DF490;
      STACK[0xC28] = (unsigned __int64)&unk_46EF43E2F7E8;
      STACK[0xC30] = (unsigned __int64)&unk_46EF43E3EA80;
      STACK[0xC38] = (unsigned __int64)sub_46EF3A2E3350;
      STACK[0xC40] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC48] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0xC50] = (unsigned __int64)&unk_46EF3A2E6D60;
      STACK[0xC58] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC60] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0xC68] = (unsigned __int64)sub_46EF3A2E6D70;
      STACK[0xC70] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC78] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0xC80] = (unsigned __int64)sub_46EF3A2E7500;
      STACK[0xC88] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC90] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0xC98] = (unsigned __int64)sub_46EF3A2E9200;
      STACK[0xCA0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xCA8] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0xCB0] = (unsigned __int64)sub_46EF3A2E92D0;
      STACK[0xCB8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xCC0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xCC8] = (unsigned __int64)sub_46EF3A2E9E10;
      STACK[0xCD0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xCD8] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0xCE0] = (unsigned __int64)sub_46EF3A2EAFC0;
      STACK[0xCE8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xCF0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0xCF8] = (unsigned __int64)sub_46EF3A2ED2A0;
      STACK[0xD00] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD08] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0xD10] = (unsigned __int64)sub_46EF3A2ED370;
      STACK[0xD18] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD20] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xD28] = (unsigned __int64)sub_46EF3A2EDF70;
      STACK[0xD30] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xD38] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0xD40] = (unsigned __int64)sub_46EF3A2EF1E0;
      STACK[0xD48] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xD50] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xD58] = (unsigned __int64)sub_46EF3A2F00A0;
      STACK[0xD60] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD68] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0xD70] = (unsigned __int64)sub_46EF3A304680;
      STACK[0xD78] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xD80] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xD88] = (unsigned __int64)sub_46EF3A304E60;
      STACK[0xD90] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD98] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xDA0] = (unsigned __int64)sub_46EF3A3052E0;
      STACK[0xDA8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xDB0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xDB8] = (unsigned __int64)sub_46EF3A3056C0;
      STACK[0xDC0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xDC8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xDD0] = (unsigned __int64)sub_46EF3A3076A0;
      STACK[0xDD8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xDE0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xDE8] = (unsigned __int64)sub_46EF3A307E20;
      STACK[0xDF0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xDF8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xE00] = (unsigned __int64)sub_46EF3A308280;
      STACK[0xE08] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xE10] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xE18] = (unsigned __int64)sub_46EF3A30B7A0;
      STACK[0xE20] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xE28] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xE30] = (unsigned __int64)sub_46EF3A30D5B0;
      STACK[0xE38] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xE40] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xE48] = (unsigned __int64)sub_46EF3A30DC30;
      STACK[0xE50] = (unsigned __int64)&unk_46EF43E40920;
      STACK[0xE58] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xE60] = (unsigned __int64)sub_46EF3A30EDE0;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 74) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
