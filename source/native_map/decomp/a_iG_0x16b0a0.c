void __fastcall sub_46EF35C5B0A0(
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
  void *v66; // [rsp+728h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x9E8], 0, 1024);
      v66 = &unk_46EF43E2F38B;
      a5 = &unk_46EF43E3F5A0;
      a6 = sub_46EF3B205DC0;
      a7 = &unk_46EF43E2E8D8;
      a8 = &unk_46EF43E3A12F;
      a9 = sub_46EF3B209180;
      a10 = &unk_46EF43E2E737;
      a11 = &unk_46EF43E2E210;
      a12 = sub_46EF3B20BFF0;
      a13 = &unk_46EF43E2E56E;
      a14 = &unk_46EF43E2F009;
      a15 = sub_46EF3B20D570;
      a16 = &unk_46EF43E2F007;
      a17 = &unk_46EF43E2F009;
      a18 = sub_46EF3B212540;
      a19 = &unk_46EF43E2EFFB;
      a20 = &unk_46EF43E3F5C4;
      a21 = sub_46EF3B213F50;
      a22 = &unk_46EF43E2E64C;
      a23 = &unk_46EF43E3F5CF;
      a24 = sub_46EF3B225890;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF3B2278F0;
      a28 = &unk_46EF43E2E8F7;
      a29 = &unk_46EF43E3F5E0;
      a30 = sub_46EF3B22EC00;
      a31 = &unk_46EF43E2F38B;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF3B242380;
      a34 = &unk_46EF43E2EDFF;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF3B246DE0;
      a37 = &unk_46EF43E2E781;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF3B249CC0;
      a40 = &unk_46EF43E2E8D8;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF3B24D870;
      a43 = &unk_46EF43E2E8F7;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF3B254980;
      a46 = &unk_46EF43E2E56A;
      a47 = &unk_46EF43E2E210;
      a48 = sub_46EF3B256E90;
      a49 = &unk_46EF43E2E711;
      a50 = &unk_46EF43E2E210;
      a51 = sub_46EF3B259240;
      a52 = &unk_46EF43E2E8F7;
      a53 = &unk_46EF43E2F110;
      a54 = sub_46EF3B25C8C0;
      a55 = &unk_46EF43E2E717;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF3B25C9B0;
      a58 = &unk_46EF43E2F09F;
      a59 = &unk_46EF43E2E210;
      a60 = sub_46EF3B25D8F0;
      a61 = &unk_46EF43E2F344;
      a62 = &unk_46EF43E2E210;
      a63 = sub_46EF3B267770;
      a64 = &unk_46EF43E2EDEC;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E3F610;
      STACK[0x918] = (unsigned __int64)sub_46EF3B268A00;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E2E978;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x930] = (unsigned __int64)sub_46EF3B26C200;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E2F38B;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E2F009;
      STACK[0x948] = (unsigned __int64)sub_46EF3B26FA10;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x960] = (unsigned __int64)sub_46EF3B274F40;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E2E719;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2F009;
      STACK[0x978] = (unsigned __int64)sub_46EF3B275C30;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x990] = (unsigned __int64)sub_46EF3B27C810;
      STACK[0x998] = (unsigned __int64)&unk_46EF43E2EDEC;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x9A8] = (unsigned __int64)sub_46EF3B27DEB0;
      STACK[0x9B0] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x9C0] = (unsigned __int64)sub_46EF3B281E20;
      STACK[0x9C8] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E3F63D;
      STACK[0x9D8] = (unsigned __int64)sub_46EF3B281F40;
      STACK[0x9E0] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x9F0] = (unsigned __int64)sub_46EF3B285E40;
      STACK[0x9F8] = (unsigned __int64)&unk_46EF43E2E75B;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E3F650;
      STACK[0xA08] = (unsigned __int64)sub_46EF3B288F30;
      STACK[0xA10] = (unsigned __int64)&unk_46EF43E2E81E;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E3AEDC;
      STACK[0xA20] = (unsigned __int64)sub_46EF3B289250;
      STACK[0xA28] = (unsigned __int64)&unk_46EF43E2E56C;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E3F680;
      STACK[0xA38] = (unsigned __int64)sub_46EF3B28B0B0;
      STACK[0xA40] = (unsigned __int64)&unk_46EF43E2E56C;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E30C90;
      STACK[0xA50] = (unsigned __int64)sub_46EF3B28BC90;
      STACK[0xA58] = (unsigned __int64)&unk_46EF43E2E717;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2FD70;
      STACK[0xA68] = (unsigned __int64)sub_46EF3B291E70;
      STACK[0xA70] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xA80] = (unsigned __int64)sub_46EF3B293F40;
      STACK[0xA88] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0xA90] = (unsigned __int64)&unk_46EF43E2FD70;
      STACK[0xA98] = (unsigned __int64)sub_46EF3B29B650;
      STACK[0xAA0] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0xAA8] = (unsigned __int64)&unk_46EF43E3F6B0;
      STACK[0xAB0] = (unsigned __int64)sub_46EF3B29DAF0;
      STACK[0xAB8] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0xAC0] = (unsigned __int64)&unk_46EF43E3F6B0;
      STACK[0xAC8] = (unsigned __int64)sub_46EF3B29FEA0;
      STACK[0xAD0] = (unsigned __int64)&unk_46EF43E2F2B4;
      STACK[0xAD8] = (unsigned __int64)&unk_46EF43E3C740;
      STACK[0xAE0] = (unsigned __int64)sub_46EF3B2A7730;
      STACK[0xAE8] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0xAF0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0xAF8] = (unsigned __int64)sub_46EF3B2A86A0;
      STACK[0xB00] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0xB08] = (unsigned __int64)&unk_46EF43E35B40;
      STACK[0xB10] = (unsigned __int64)&unk_46EF3B2B6580;
      STACK[0xB18] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0xB20] = (unsigned __int64)&unk_46EF43E3F6D0;
      STACK[0xB28] = (unsigned __int64)sub_46EF3B2B6590;
      STACK[0xB30] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0xB38] = (unsigned __int64)&unk_46EF43E2E950;
      STACK[0xB40] = (unsigned __int64)sub_46EF3B2B8830;
      STACK[0xB48] = (unsigned __int64)&unk_46EF43E2EDEA;
      STACK[0xB50] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0xB58] = (unsigned __int64)sub_46EF3B2C3CE0;
      STACK[0xB60] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0xB68] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0xB70] = (unsigned __int64)sub_46EF3B2D5160;
      STACK[0xB78] = (unsigned __int64)&unk_46EF43E3F6F0;
      STACK[0xB80] = (unsigned __int64)&unk_46EF43E3F710;
      STACK[0xB88] = (unsigned __int64)sub_46EF3B2DD0A0;
      STACK[0xB90] = (unsigned __int64)&unk_46EF43E2F7E8;
      STACK[0xB98] = (unsigned __int64)&unk_46EF43E2F350;
      STACK[0xBA0] = (unsigned __int64)sub_46EF3B2DD270;
      STACK[0xBA8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xBB0] = (unsigned __int64)&unk_46EF43E3CD96;
      STACK[0xBB8] = (unsigned __int64)sub_46EF3B2DD480;
      STACK[0xBC0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xBC8] = (unsigned __int64)&unk_46EF43E33140;
      STACK[0xBD0] = (unsigned __int64)&unk_46EF3B2DD520;
      STACK[0xBD8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xBE0] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0xBE8] = (unsigned __int64)sub_46EF3B2DD530;
      STACK[0xBF0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xBF8] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0xC00] = (unsigned __int64)sub_46EF3B2DDCC0;
      STACK[0xC08] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC10] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0xC18] = (unsigned __int64)sub_46EF3B2DF9C0;
      STACK[0xC20] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC28] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0xC30] = (unsigned __int64)sub_46EF3B2DFA90;
      STACK[0xC38] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC40] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xC48] = (unsigned __int64)sub_46EF3B2E05D0;
      STACK[0xC50] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xC58] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0xC60] = (unsigned __int64)sub_46EF3B2E1780;
      STACK[0xC68] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xC70] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0xC78] = (unsigned __int64)sub_46EF3B2E3A60;
      STACK[0xC80] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xC88] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0xC90] = (unsigned __int64)sub_46EF3B2E3B30;
      STACK[0xC98] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xCA0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xCA8] = (unsigned __int64)sub_46EF3B2E4730;
      STACK[0xCB0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xCB8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0xCC0] = (unsigned __int64)sub_46EF3B2E59A0;
      STACK[0xCC8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xCD0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xCD8] = (unsigned __int64)sub_46EF3B2E6860;
      STACK[0xCE0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xCE8] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0xCF0] = (unsigned __int64)sub_46EF3B2F0E70;
      STACK[0xCF8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xD00] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xD08] = (unsigned __int64)sub_46EF3B2F1650;
      STACK[0xD10] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD18] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xD20] = (unsigned __int64)sub_46EF3B2F1AD0;
      STACK[0xD28] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xD30] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xD38] = (unsigned __int64)sub_46EF3B2F1EB0;
      STACK[0xD40] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xD48] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xD50] = (unsigned __int64)sub_46EF3B2F3E90;
      STACK[0xD58] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xD60] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xD68] = (unsigned __int64)sub_46EF3B2F4610;
      STACK[0xD70] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xD78] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xD80] = (unsigned __int64)sub_46EF3B2F4A70;
      STACK[0xD88] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xD90] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xD98] = (unsigned __int64)sub_46EF3B2F7F90;
      STACK[0xDA0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xDA8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xDB0] = (unsigned __int64)sub_46EF3B2F9DA0;
      STACK[0xDB8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xDC0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xDC8] = (unsigned __int64)sub_46EF3B2FA420;
      STACK[0xDD0] = (unsigned __int64)&unk_46EF43E3F740;
      STACK[0xDD8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xDE0] = (unsigned __int64)sub_46EF3B2FB5D0;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 72) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
