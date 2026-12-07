void __fastcall sub_46EF35CB4FB0(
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
  void *v66; // [rsp+608h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x8C8], 0, 712);
      v66 = &unk_46EF43E2E612;
      a5 = &unk_46EF43E2F322;
      a6 = sub_46EF430E5E10;
      a7 = &unk_46EF43E2E64C;
      a8 = &unk_46EF43E2F32D;
      a9 = sub_46EF430F2FF0;
      a10 = &unk_46EF43E2E242;
      a11 = &unk_46EF43E2F337;
      a12 = sub_46EF4310D650;
      a13 = &unk_46EF43E2F342;
      a14 = &unk_46EF43E2EF60;
      a15 = sub_46EF4310D750;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2EF60;
      a18 = sub_46EF4310D850;
      a19 = &unk_46EF43E2EDEA;
      a20 = &unk_46EF43E2E713;
      a21 = sub_46EF4310D950;
      a22 = &unk_46EF43E2E85E;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF4310DA50;
      a25 = &unk_46EF43E2EFFB;
      a26 = &unk_46EF43E2EF60;
      a27 = sub_46EF4310DB50;
      a28 = &unk_46EF43E2F38B;
      a29 = &unk_46EF43E2EF60;
      a30 = sub_46EF4310DC50;
      a31 = &unk_46EF43E2E354;
      a32 = &unk_46EF43E2E564;
      a33 = sub_46EF4310DD50;
      a34 = &unk_46EF43E2E999;
      a35 = &unk_46EF43E2E564;
      a36 = sub_46EF4310DE50;
      a37 = &unk_46EF43E2E2C0;
      a38 = &unk_46EF43E2E564;
      a39 = sub_46EF4310DF50;
      a40 = &unk_46EF43E2E8F7;
      a41 = &unk_46EF43E2E713;
      a42 = sub_46EF4310E050;
      a43 = &unk_46EF43E2EDE8;
      a44 = &unk_46EF43E2E564;
      a45 = sub_46EF4310E150;
      a46 = &unk_46EF43E2F33E;
      a47 = &unk_46EF43E2E564;
      a48 = sub_46EF4310E250;
      a49 = &unk_46EF43E2E56A;
      a50 = &unk_46EF43E2EF60;
      a51 = sub_46EF4310E350;
      a52 = &unk_46EF43E2E354;
      a53 = &unk_46EF43E2E713;
      a54 = sub_46EF4310E450;
      a55 = &unk_46EF43E2F2B4;
      a56 = &unk_46EF43E2E713;
      a57 = sub_46EF4310E550;
      a58 = &unk_46EF43E2EDEC;
      a59 = &unk_46EF43E2E713;
      a60 = sub_46EF4310E650;
      a61 = &unk_46EF43E2F3F2;
      a62 = &unk_46EF43E2E713;
      a63 = sub_46EF4310E750;
      a64 = &unk_46EF43E2E999;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2F350;
      STACK[0x7F8] = (unsigned __int64)sub_46EF4310E850;
      STACK[0x800] = (unsigned __int64)&unk_46EF43E2EDE8;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E48742;
      STACK[0x810] = (unsigned __int64)sub_46EF4310E950;
      STACK[0x818] = (unsigned __int64)&unk_46EF43E2E568;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E48750;
      STACK[0x828] = (unsigned __int64)sub_46EF4310EA50;
      STACK[0x830] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E48750;
      STACK[0x840] = (unsigned __int64)sub_46EF4310EB50;
      STACK[0x848] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x858] = (unsigned __int64)sub_46EF4310EC50;
      STACK[0x860] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x870] = (unsigned __int64)sub_46EF4310ED50;
      STACK[0x878] = (unsigned __int64)&unk_46EF43E2E589;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E48750;
      STACK[0x888] = (unsigned __int64)sub_46EF4310EE50;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E2E8D8;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E48750;
      STACK[0x8A0] = (unsigned __int64)sub_46EF4310EF50;
      STACK[0x8A8] = (unsigned __int64)&unk_46EF43E2E719;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E48775;
      STACK[0x8B8] = (unsigned __int64)sub_46EF4310F050;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E48775;
      STACK[0x8D0] = (unsigned __int64)sub_46EF4310F150;
      STACK[0x8D8] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E48775;
      STACK[0x8E8] = (unsigned __int64)sub_46EF4310F250;
      STACK[0x8F0] = (unsigned __int64)&unk_46EF43E2E85E;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x900] = (unsigned __int64)sub_46EF4310F350;
      STACK[0x908] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E48775;
      STACK[0x918] = (unsigned __int64)sub_46EF4310F450;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E48775;
      STACK[0x930] = (unsigned __int64)sub_46EF4310F550;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E48750;
      STACK[0x948] = (unsigned __int64)sub_46EF4310F650;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E2F2B4;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x960] = (unsigned __int64)sub_46EF4310F750;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x978] = (unsigned __int64)sub_46EF4310F850;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x990] = (unsigned __int64)sub_46EF4310F950;
      STACK[0x998] = (unsigned __int64)&unk_46EF43E2E58D;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E4876B;
      STACK[0x9A8] = (unsigned __int64)sub_46EF43112180;
      STACK[0x9B0] = (unsigned __int64)&unk_46EF43E2EDEE;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E48780;
      STACK[0x9C0] = (unsigned __int64)sub_46EF4310FA50;
      STACK[0x9C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x9D8] = (unsigned __int64)&unk_46EF4310FB50;
      STACK[0x9E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x9F0] = (unsigned __int64)sub_46EF4310FB60;
      STACK[0x9F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0xA08] = (unsigned __int64)sub_46EF43110450;
      STACK[0xA10] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0xA20] = (unsigned __int64)sub_46EF43112280;
      STACK[0xA28] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0xA38] = (unsigned __int64)sub_46EF43112350;
      STACK[0xA40] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xA50] = (unsigned __int64)sub_46EF43112EC0;
      STACK[0xA58] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0xA68] = (unsigned __int64)sub_46EF43114070;
      STACK[0xA70] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xA80] = (unsigned __int64)sub_46EF43114F30;
      STACK[0xA88] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0xA90] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0xA98] = (unsigned __int64)sub_46EF43115B50;
      STACK[0xAA0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xAA8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xAB0] = (unsigned __int64)sub_46EF43116330;
      STACK[0xAB8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xAC0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xAC8] = (unsigned __int64)sub_46EF431167B0;
      STACK[0xAD0] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0xAD8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xAE0] = (unsigned __int64)sub_46EF43116B90;
      STACK[0xAE8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xAF0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xAF8] = (unsigned __int64)sub_46EF43118B70;
      STACK[0xB00] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xB08] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xB10] = (unsigned __int64)sub_46EF431192F0;
      STACK[0xB18] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0xB20] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xB28] = (unsigned __int64)sub_46EF43119750;
      STACK[0xB30] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xB38] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xB40] = (unsigned __int64)sub_46EF4311CC70;
      STACK[0xB48] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xB50] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xB58] = (unsigned __int64)sub_46EF4311EA80;
      STACK[0xB60] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xB68] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xB70] = (unsigned __int64)sub_46EF4311F100;
      STACK[0xB78] = (unsigned __int64)&unk_46EF43E487A0;
      STACK[0xB80] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xB88] = (unsigned __int64)sub_46EF431202B0;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 59) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
