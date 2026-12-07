__int64 *__fastcall sub_46EF35C59FC0(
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
        void *a45,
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
  void *v67; // [rsp+338h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5F8] = 0;
      *(_OWORD *)&STACK[0x608] = 0;
      v67 = &unk_46EF43E2F33C;
      a5 = &unk_46EF43E2E570;
      a6 = sub_46EF38A3AD30;
      a7 = &unk_46EF43E2F007;
      a8 = &unk_46EF43E3F430;
      a9 = sub_46EF38A3D530;
      a10 = &unk_46EF43E2E354;
      a11 = &unk_46EF43E3F430;
      a12 = sub_46EF38A46E50;
      a13 = &unk_46EF43E2E568;
      a14 = &unk_46EF43E2E570;
      a15 = sub_46EF38A57B60;
      a16 = &unk_46EF43E2E711;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF38A5B140;
      a19 = &unk_46EF43E2EDEC;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF38A5CA70;
      a22 = &unk_46EF43E2E719;
      a23 = &unk_46EF43E3F430;
      a24 = sub_46EF38A68EB0;
      a25 = &unk_46EF43E2F33E;
      a26 = &unk_46EF43E3F430;
      a27 = sub_46EF38A786C0;
      a28 = &unk_46EF43E2E612;
      a29 = &unk_46EF43E2E570;
      a30 = sub_46EF38A8EA60;
      a31 = &unk_46EF43E2E58D;
      a32 = &unk_46EF43E2E570;
      a33 = sub_46EF38A92690;
      a34 = &unk_46EF43E2E711;
      a35 = &unk_46EF43E2E570;
      a36 = sub_46EF38A9BEC0;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2FD70;
      a39 = sub_46EF38AA1A70;
      a40 = &unk_46EF43E2E1FF;
      a41 = &unk_46EF43E30C40;
      a42 = sub_46EF38AA3F10;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E229;
      a45 = &unk_46EF38AAB110;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E591;
      a48 = sub_46EF38AAB120;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E597;
      a51 = sub_46EF38AAD400;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E5A0;
      a54 = sub_46EF38AAD500;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E4C0;
      a57 = sub_46EF38AAE100;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E238;
      a60 = sub_46EF38AAF370;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF38AB0230;
      a64 = &unk_46EF43E2E242;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x528] = (unsigned __int64)sub_46EF38ABAF70;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x540] = (unsigned __int64)sub_46EF38ABB750;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x558] = (unsigned __int64)sub_46EF38ABBBD0;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x570] = (unsigned __int64)sub_46EF38ABBFB0;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x588] = (unsigned __int64)sub_46EF38ABDF90;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF38ABE710;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5B8] = (unsigned __int64)sub_46EF38ABEB70;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5D0] = (unsigned __int64)sub_46EF38AC2090;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5E8] = (unsigned __int64)sub_46EF38AC3EA0;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x600] = (unsigned __int64)sub_46EF38AC4520;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E3F450;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x618] = (unsigned __int64)sub_46EF38AC56D0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            31);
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
