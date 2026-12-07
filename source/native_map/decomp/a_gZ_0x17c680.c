void __fastcall sub_46EF35C6C680(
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
  void *v66; // [rsp+578h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x838], 0, 592);
      v66 = &unk_46EF43E2E717;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF393E34C0;
      a7 = &unk_46EF43E2F344;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF393E33C0;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E32010;
      a12 = sub_46EF393E35C0;
      a13 = &unk_46EF43E2EFFB;
      a14 = &unk_46EF43E30D0D;
      a15 = sub_46EF393E36C0;
      a16 = &unk_46EF43E2F4EC;
      a17 = &unk_46EF43E35B20;
      a18 = sub_46EF393E37C0;
      a19 = &unk_46EF43E2E354;
      a20 = &unk_46EF43E2E564;
      a21 = sub_46EF393E38C0;
      a22 = &unk_46EF43E2E562;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF393E6950;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E564;
      a27 = sub_46EF393E6A50;
      a28 = &unk_46EF43E2F4EC;
      a29 = &unk_46EF43E32010;
      a30 = sub_46EF393EACA0;
      a31 = &unk_46EF43E2E58D;
      a32 = &unk_46EF43E2E564;
      a33 = sub_46EF393F4B00;
      a34 = &unk_46EF43E2E64C;
      a35 = &unk_46EF43E2E64E;
      a36 = sub_46EF393F4C40;
      a37 = &unk_46EF43E2EDD2;
      a38 = &unk_46EF43E2E64E;
      a39 = sub_46EF393F7310;
      a40 = &unk_46EF43E2F340;
      a41 = &unk_46EF43E2E64E;
      a42 = sub_46EF393FA320;
      a43 = &unk_46EF43E2E56E;
      a44 = &unk_46EF43E2E64E;
      a45 = sub_46EF393FD300;
      a46 = &unk_46EF43E2E8D8;
      a47 = &unk_46EF43E2E64E;
      a48 = sub_46EF39400DA0;
      a49 = &unk_46EF43E2E562;
      a50 = &unk_46EF43E2EF60;
      a51 = sub_46EF39404850;
      a52 = &unk_46EF43E2E81E;
      a53 = &unk_46EF43E2EF60;
      a54 = sub_46EF3940AFC0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2EF60;
      a57 = sub_46EF394102B0;
      a58 = &unk_46EF43E2E6CD;
      a59 = &unk_46EF43E2E564;
      a60 = sub_46EF39413D20;
      a61 = &unk_46EF43E2E56A;
      a62 = &unk_46EF43E2E713;
      a63 = sub_46EF39413E60;
      a64 = &unk_46EF43E2F340;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E713;
      STACK[0x768] = (unsigned __int64)sub_46EF39416530;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2EDFF;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x780] = (unsigned __int64)sub_46EF39418C00;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2F698;
      STACK[0x798] = (unsigned __int64)sub_46EF3941BA50;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2F3A1;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2EF60;
      STACK[0x7B0] = (unsigned __int64)sub_46EF3941F150;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2EDEC;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x7C8] = (unsigned __int64)sub_46EF39423590;
      STACK[0x7D0] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2E713;
      STACK[0x7E0] = (unsigned __int64)sub_46EF39423690;
      STACK[0x7E8] = (unsigned __int64)&unk_46EF43E2EDFF;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2EF60;
      STACK[0x7F8] = (unsigned __int64)sub_46EF39423790;
      STACK[0x800] = (unsigned __int64)&unk_46EF43E2EDEE;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E2EF60;
      STACK[0x810] = (unsigned __int64)sub_46EF39425E80;
      STACK[0x818] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E2E713;
      STACK[0x828] = (unsigned __int64)sub_46EF39428580;
      STACK[0x830] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E411F2;
      STACK[0x840] = (unsigned __int64)sub_46EF3942AC90;
      STACK[0x848] = (unsigned __int64)&unk_46EF43E2F4EC;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E411FB;
      STACK[0x858] = (unsigned __int64)sub_46EF3942AD90;
      STACK[0x860] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x870] = (unsigned __int64)sub_46EF3942AE90;
      STACK[0x878] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x888] = (unsigned __int64)sub_46EF3942FD50;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x8A0] = (unsigned __int64)sub_46EF39430000;
      STACK[0x8A8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x8B8] = (unsigned __int64)sub_46EF394302B0;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF394366B0;
      STACK[0x8D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x8E8] = (unsigned __int64)sub_46EF394366C0;
      STACK[0x8F0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x900] = (unsigned __int64)sub_46EF39436FB0;
      STACK[0x908] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x918] = (unsigned __int64)sub_46EF39438CE0;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x930] = (unsigned __int64)sub_46EF39438DB0;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x948] = (unsigned __int64)sub_46EF394398F0;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x960] = (unsigned __int64)sub_46EF3943AAA0;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x978] = (unsigned __int64)sub_46EF3943B960;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x990] = (unsigned __int64)sub_46EF39443700;
      STACK[0x998] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x9A8] = (unsigned __int64)sub_46EF39443EE0;
      STACK[0x9B0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x9C0] = (unsigned __int64)sub_46EF39444360;
      STACK[0x9C8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x9D8] = (unsigned __int64)sub_46EF39444740;
      STACK[0x9E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x9F0] = (unsigned __int64)sub_46EF39446720;
      STACK[0x9F8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xA08] = (unsigned __int64)sub_46EF39446EA0;
      STACK[0xA10] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xA20] = (unsigned __int64)sub_46EF39447300;
      STACK[0xA28] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xA38] = (unsigned __int64)sub_46EF3944A820;
      STACK[0xA40] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xA50] = (unsigned __int64)sub_46EF3944C640;
      STACK[0xA58] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xA68] = (unsigned __int64)sub_46EF3944CCC0;
      STACK[0xA70] = (unsigned __int64)&unk_46EF43E41210;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xA80] = (unsigned __int64)sub_46EF3944DE70;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 54) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
