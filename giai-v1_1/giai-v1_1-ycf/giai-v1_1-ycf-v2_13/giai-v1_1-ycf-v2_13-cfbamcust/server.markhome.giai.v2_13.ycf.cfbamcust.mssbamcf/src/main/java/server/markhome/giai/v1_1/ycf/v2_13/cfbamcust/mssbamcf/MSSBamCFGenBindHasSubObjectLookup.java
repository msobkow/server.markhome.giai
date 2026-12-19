/*
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model

import java.util.Iterator;
import java.util.SortedMap;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cfcore.MssCF.*;
import org.msscf.msscf.v2_13.cfbam.CFBam.ICFBamSchema;
import org.msscf.msscf.v2_13.cfbam.CFBamObj.*;

public class MSSBamCFGenBindHasSubObjectLookup
	extends MssCFGenBindObj
{
	private static final long serialVersionUID = 1L;

	public MSSBamCFGenBindHasSubObjectLookup() {
		super();
	}

	public MSSBamCFGenBindHasSubObjectLookup(
		MSSBamCFEngine argSchema,
		String toolset,
		String scopeDefClassName,
		String genDefClassName,
		String itemName)
	{
		super( argSchema, toolset, scopeDefClassName, genDefClassName, itemName);
	}

	public String expandBody( MssCFGenContext genContext ) {
		ICFLibAnyObj genDef;
		final String S_ProcName = "expandBody";

		if (genContext == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"genContext" );
		}

		genDef = genContext.getGenDef();
		if (genDef == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"genContext.GenDef" );
		}

		if( ! ( genDef instanceof ICFBamTableObj ) ) { 
			throw new CFLibUnsupportedClassException( getClass(),
				S_ProcName,
				"genDef",
				genDef,
				"ICFBamTableObj" );
		}
		ICFBamTableObj tableObj = (ICFBamTableObj)genDef;

		ICFBamRelationObj relationDef = null;
		Iterator<ICFBamRelationObj> iter;
		Iterator<ICFBamRelationObj> iterTableRelations;
		ICFBamRelationObj scanRelation;
		ICFBamTableObj targetTable;
		ICFBamTableObj scanTable;
		ICFBamSchema.RelationTypeEnum relationType;
		ICFBamRelationObj superRelation;

		iterTableRelations = tableObj.getOptionalComponentsRelation().iterator();
		while( iterTableRelations.hasNext() ) {
			relationDef = iterTableRelations.next();
			relationType = relationDef.getRequiredRelationType();
			if( relationType == ICFBamSchema.RelationTypeEnum.Lookup ) {
				targetTable = relationDef.getRequiredLookupToTable();
				scanTable = relationDef.getRequiredContainerFromTable();
				while( scanTable != null ) {
					iter = scanTable.getOptionalComponentsRelation().iterator();
					while( iter.hasNext() ) {
						scanRelation = iter.next();
						relationType = scanRelation.getRequiredRelationType();
						if( ( relationType == ICFBamSchema.RelationTypeEnum.Components )
						 || ( relationType == ICFBamSchema.RelationTypeEnum.Children )
						 || ( relationType == ICFBamSchema.RelationTypeEnum.Components ) )
						{
							if( targetTable == scanRelation.getRequiredLookupToTable() ) {
								return( "yes" );
							}
						}
					}

					superRelation = MSSBamCFTableObj.getSuperClassRelation( scanTable );
					if( superRelation != null ) {
						scanTable = superRelation.getRequiredLookupToTable();
					}
					else {
						scanTable = null;
					}
				}
			}
		}

		return( "no" );
	}
}
