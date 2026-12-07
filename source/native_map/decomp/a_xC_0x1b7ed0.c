void __fastcall sub_46EF35CA7ED0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        void *a6,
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
  void *v66; // [rsp+488h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x748], 0, 352);
      v66 = &unk_46EF43E2F4EC;
      a5 = &unk_46EF43E2E564;
      a6 = &unk_46EF42732AB0;
      a7 = &unk_46EF43E2E6CD;
      a8 = &unk_46EF43E47712;
      a9 = sub_46EF42732AC0;
      a10 = &unk_46EF43E2E978;
      a11 = &unk_46EF43E4771B;
      a12 = sub_46EF42733070;
      a13 = &unk_46EF43E2EDE8;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF42735060;
      a16 = &unk_46EF43E2E8F7;
      a17 = &unk_46EF43E47725;
      a18 = sub_46EF42736F50;
      a19 = &unk_46EF43E2E8F7;
      a20 = &unk_46EF43E2E23E;
      a21 = sub_46EF427397B0;
      a22 = &unk_46EF43E2E589;
      a23 = &unk_46EF43E4771B;
      a24 = sub_46EF4273C690;
      a25 = &unk_46EF43E2E568;
      a26 = &unk_46EF43E47725;
      a27 = sub_46EF427441D0;
      a28 = &unk_46EF43E2E999;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF4274A370;
      a31 = &unk_46EF43E2E711;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF42751270;
      a34 = &unk_46EF43E2EDFF;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF42754410;
      a37 = &unk_46EF43E2E978;
      a38 = &unk_46EF43E2E23E;
      a39 = sub_46EF42756B80;
      a40 = &unk_46EF43E2E999;
      a41 = &unk_46EF43E2F019;
      a42 = sub_46EF427574B0;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E23E;
      a45 = sub_46EF4275B110;
      a46 = &unk_46EF43E2F09F;
      a47 = &unk_46EF43E2E713;
      a48 = sub_46EF4275B2A0;
      a49 = &unk_46EF43E2F10D;
      a50 = &unk_46EF43E2E713;
      a51 = sub_46EF4275B3A0;
      a52 = &unk_46EF43E2F4EC;
      a53 = &unk_46EF43E47712;
      a54 = sub_46EF4275B4A0;
      a55 = &unk_46EF43E2E711;
      a56 = &unk_46EF43E2F350;
      a57 = sub_46EF4275B5A0;
      a58 = &unk_46EF43E2E8A2;
      a59 = &unk_46EF43E33640;
      a60 = sub_46EF4275B6A0;
      a61 = &unk_46EF43E2EDEE;
      a62 = &unk_46EF43E2E564;
      a63 = sub_46EF4275B7A0;
      a64 = &unk_46EF43E2E56A;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x678] = (unsigned __int64)sub_46EF4275B8A0;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x690] = (unsigned __int64)sub_46EF4275B9A0;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E564;
      STACK[0x6A8] = (unsigned __int64)sub_46EF4275BAA0;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E3F241;
      STACK[0x6C0] = (unsigned __int64)sub_46EF4275BBA0;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E4772F;
      STACK[0x6D8] = (unsigned __int64)sub_46EF4275BCA0;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E47738;
      STACK[0x6F0] = (unsigned __int64)sub_46EF4275BDA0;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E47747;
      STACK[0x708] = (unsigned __int64)sub_46EF4275BEA0;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E47747;
      STACK[0x720] = (unsigned __int64)sub_46EF4275BFA0;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2F007;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E47760;
      STACK[0x738] = (unsigned __int64)sub_46EF4275C0A0;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E4777B;
      STACK[0x750] = (unsigned __int64)sub_46EF4275C1A0;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E4778A;
      STACK[0x768] = (unsigned __int64)sub_46EF4275C2A0;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x780] = (unsigned __int64)&unk_46EF4275C3A0;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2F344;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x798] = (unsigned __int64)sub_46EF4275C3B0;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E47799;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7B0] = (unsigned __int64)sub_46EF4275D270;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x7C8] = (unsigned __int64)sub_46EF42763E10;
      STACK[0x7D0] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x7E0] = (unsigned __int64)sub_46EF4275F890;
      STACK[0x7E8] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x7F8] = (unsigned __int64)sub_46EF4276A4C0;
      STACK[0x800] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x810] = (unsigned __int64)sub_46EF4275FD10;
      STACK[0x818] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x828] = (unsigned __int64)sub_46EF42760490;
      STACK[0x830] = (unsigned __int64)&unk_46EF43E2F38B;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x840] = (unsigned __int64)sub_46EF427608F0;
      STACK[0x848] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x858] = (unsigned __int64)sub_46EF427645F0;
      STACK[0x860] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x870] = (unsigned __int64)sub_46EF42766400;
      STACK[0x878] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x888] = (unsigned __int64)sub_46EF42766A80;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E477A0;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x8A0] = (unsigned __int64)sub_46EF42767C30;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 44) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
