// Description: Java 25 base object instance implementation for GelIterator

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import com.github.msobkow.cfcore.MssCF.*;

public class GiKbGelIteratorObj
	extends GiKbGelInstructionObj
	implements IGiKbGelIteratorObj
{

	public GiKbGelIteratorObj() {
		super();
	}

	public GiKbGelIteratorObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelIteratorTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelIterator" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredGelInstId();
		objName = Long.toString( val );
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public IGiKbGelInstructionObj realise() {
		IGiKbGelIteratorObj retobj = ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().realiseGelIterator(
			(IGiKbGelIteratorObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().reallyDeepDisposeGelIterator( (IGiKbGelIteratorObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelIteratorObj retobj = ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().readGelIteratorByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelIteratorObj retobj = ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().readGelIteratorByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelIteratorTableObj getGelIteratorTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelIterator().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredGelCacheId(),
						getPKey().getRequiredGelInstId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelIterator ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelIteratorRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public IGiKbGelIterator getGelIteratorRec() {
		return( (IGiKbGelIterator)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelIteratorObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelIteratorObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().lockGelIterator( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelIteratorEditObj getEditAsGelIterator() {
		return( (IGiKbGelIteratorEditObj)edit );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredGelCacheId() {
		return( getPKey().getRequiredGelCacheId() );
	}

	@Override
	public long getRequiredGelInstId() {
		return( getPKey().getRequiredGelInstId() );
	}

	@Override
	public String getRequiredIteratorName() {
		return( getGelIteratorRec().getRequiredIteratorName() );
	}

	@Override
	public String getOptionalExpandBefore() {
		return( getGelIteratorRec().getOptionalExpandBefore() );
	}

	@Override
	public String getOptionalExpandFirst() {
		return( getGelIteratorRec().getOptionalExpandFirst() );
	}

	@Override
	public String getRequiredExpandEach() {
		return( getGelIteratorRec().getRequiredExpandEach() );
	}

	@Override
	public String getOptionalExpandLast() {
		return( getGelIteratorRec().getOptionalExpandLast() );
	}

	@Override
	public String getOptionalExpandLone() {
		return( getGelIteratorRec().getOptionalExpandLone() );
	}

	@Override
	public String getOptionalExpandEmpty() {
		return( getGelIteratorRec().getOptionalExpandEmpty() );
	}

	@Override
	public String getOptionalExpandAfter() {
		return( getGelIteratorRec().getOptionalExpandAfter() );
	}

	public String expand( MssCFGenContext genContext ) {
		String						itemExpansion = null;
		ICFLibAnyObj				detailDef = null;
		MssCFGenContext				detailContext = null;
		int							idx;
		int							numItems = 0;
		List<ICFLibAnyObj>		detailList;

		IGiKbGenItemObj		itemBefore = null;
		IGiKbGenItemObj		itemAfter = null;
		IGiKbGenItemObj		itemEmpty = null;

		IGiKbGenItemObj		itemRule = null;

		String					failedBefore = null;
		String					failedFirst = null;
		String					failedEach = null;
		String					failedLast = null;
		String					failedAfter = null;
		String					failedLone = null;
		String					failedEmpty = null;

		String					expansion = null;
		MssCFGenContext			subContext = null;

		final String S_ProcName = "GiKbGelIteratorObj.expand() ";

		String				iteratorName = getRequiredIteratorName();
		String				bodyBefore = getOptionalExpandBefore();
		String				bodyFirst = getOptionalExpandFirst();
		String				bodyEach = getRequiredExpandEach();
		String				bodyLast = getOptionalExpandLast();
		String				bodyAfter = getOptionalExpandAfter();
		String				bodyLone = getOptionalExpandLone();
		String				bodyEmpty = getOptionalExpandEmpty();

		String generatingBuild = genContext.getGeneratingBuild();
		MssCFEngine genEngine = genContext.getGenEngine();

		IGiKbGenItemObj genItem = genEngine.findContextItem(genContext, iteratorName );
		if( genItem == null ) {
			genEngine.getLog().message( "Could not find iterator \""
				+ iteratorName
				+ "\" attempting to expand \""
				+ "$" + getRequiredSourceText() + "$\"" );
			return( null );
		}

		if( ! ( genItem instanceof MssCFGenIteratorObj ) ) {
			genEngine.getLog().message( "Context item \""
				+ iteratorName
				+ "\" must be a MssCFGenIteratorObj, not a "
				+ genItem.getClass().getPackage().getName() + "." + genItem.getClass().getSimpleName()
				+ ".  \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

		MssCFGenIteratorObj	iterator = (MssCFGenIteratorObj)genItem;

		String detailClassName;
		if (iterator.getDetailClass() != null) {
			detailClassName = iterator.getDetailClass().getRequiredName();
		}
		else {
			detailClassName = genEngine.getAnyClassName();
		}

		iteratorName = iterator.getRequiredName();

		if( ( iteratorName == null ) || ( 0 == iteratorName.length() ) ) {
			throw new RuntimeException( S_ProcName +  "Iterator is not properly named" );
		}

		if( ( detailClassName == null ) || ( 0 == detailClassName.length() ) ) {
			throw new RuntimeException( S_ProcName +  "Iterator must specify a detail class name" );
		}

	//	Create a sub-context for locating the iterators

		subContext = genEngine.getGenContextFactory().newGenContext( generatingBuild,
			genContext,
			detailClassName,
			null );
		subContext.setPrevContext( genContext );

		if( bodyBefore != null ) {
			failedBefore = "$" + bodyBefore + "$";
			itemBefore = genEngine.findContextItem( genContext, bodyBefore );
			if( itemBefore == null ) {
				genEngine.getLog().message( "Could not find expansion item for iterator \""
					+ iteratorName
					+ "\" "
					+ MssCFGelCompiler._ITERATOR_BEFORE
					+ " \""
					+ bodyBefore
					+ "\"" );
			}
		}

		if( bodyAfter != null ) {
			failedAfter = "$" + bodyAfter + "$";
			itemAfter = genEngine.findContextItem( genContext, bodyAfter );
			if( itemAfter == null ) {
				genEngine.getLog().message( "Could not find expansion item for iterator \""
					+ iteratorName
					+ "\" "
					+ MssCFGelCompiler._ITERATOR_AFTER
					+ " \""
					+ bodyAfter
					+ "\"" );
			}
		}

		if( bodyEmpty != null ) {
			failedEmpty = "$" + bodyEmpty + "$";
			if( ! bodyEmpty.equals( MssCFGelCompiler._ITERATOR_EMPTY ) ) {
				itemEmpty = genEngine.findContextItem( genContext, bodyEmpty );
				if( itemEmpty == null ) {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_EMPTY
						+ " \""
						+ bodyEmpty
						+ "\"" );
				}
			}
		}

		if( bodyFirst != null ) {
			failedFirst = "$" + bodyFirst + "$";
		}

		if( bodyEach != null ) {
			failedEach = "$" + bodyEach + "$";
		}

		if( bodyLast != null ) {
			failedLast = "$" + bodyLast + "$";
		}

		if( bodyLone != null ) {
			failedLone = "$" + bodyLone + "$";
		}

	//	compile the iteration.  If we got a null iteration back, something
	//	went wrong and we treat the expansion as being in error.

		detailList = iterator.getDetailList( genContext );
		if( detailList == null ) {
			genEngine.getLog().message( "Could not get "
				+ iteratorName
				+ " detail object iteration.  \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

	//	Prepare to perform the expansions

		expansion = "";

	//	If a BEFORE item is provided, we always expand it using the CURRENT
	//	context, not a sub-context.

		if( bodyBefore != null ) {
			if( itemBefore != null ) {
				itemExpansion = genContext.expandItemBody( itemBefore );
				if( itemExpansion != null ) {
					expansion = expansion + itemExpansion;
				}
				else {
					expansion = expansion + failedBefore;
				}
			}
			else {
				expansion = expansion + failedBefore;
			}
		}

	//	How we perform the expansion depends on what iterator limbs
	//	have been specified and on the number of items to process.

		numItems = detailList.size();

		//	If the detail set is empty, expand EMPTY if it's provided

		if( numItems == 0 ) {
			if( bodyEmpty != null ) {
				if( itemEmpty != null ) {
					itemExpansion = genContext.expandItemBody( itemEmpty );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedEmpty;
					}
				}
				else if( ! bodyEmpty.equals( MssCFGelCompiler._ITERATOR_EMPTY ) ) {
					expansion = expansion + failedEmpty;
				}
			}
			else {
				genEngine.getLog().message( "Expansion of iterator \"" + iteratorName + "\" returned an empty set" );
			}
		}

	//	If the detail set has one item, preferentially expand one of
	//	LONE, LAST, FIRST, or EACH limb

		else if( numItems == 1 ) {

			detailDef = detailList.get(0);
			detailContext = genEngine.getGenContextFactory().newGenContext( generatingBuild,
				genContext,
				detailDef.getGenDefName(),
				detailDef );
			detailContext.setPrevContext( genContext );

			if( bodyLone != null ) {
				itemRule = genEngine.findContextItem( detailContext, bodyLone );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedLone;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_LONE
						+ " \""
						+ bodyLone
						+ "\"" );
					expansion = expansion + failedLone;
				}
			}
			else if( bodyFirst != null ) {
				itemRule = genEngine.findContextItem( detailContext, bodyFirst );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedFirst;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_FIRST
						+ " \""
						+ bodyFirst
						+ "\"" );
					expansion = expansion + failedFirst;
				}
			}
			else if( bodyLast != null ) {
				itemRule = genEngine.findContextItem( detailContext, bodyLast );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedLast;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_LAST
						+ " \""
						+ bodyLast
						+ "\"" );
					expansion = expansion + failedLast;
				}
			}
			else {
				itemRule = genEngine.findContextItem( detailContext, bodyEach );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedEach;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_EACH
						+ " \""
						+ bodyEach
						+ "\"" );
					expansion = expansion + failedEach;
				}
			}
		}
		else {

	//	If the detail set has n items:

	//		The first item is expanded by FIRST or EACH

			detailDef = detailList.get(0);
			detailContext = genEngine.getGenContextFactory().newGenContext( generatingBuild,
				genContext,
				detailDef.getGenDefName(),
				detailDef );
			detailContext.setPrevContext( genContext );

			if( bodyFirst != null ) {
				itemRule = genEngine.findContextItem( detailContext, bodyFirst );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedFirst;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_FIRST
						+ " \""
						+ bodyFirst
						+ "\"" );
					expansion = expansion + failedFirst;
				}
			}
			else {
				itemRule = genEngine.findContextItem( detailContext, bodyEach );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedEach;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_EACH
						+ " \""
						+ bodyEach
						+ "\"" );
					expansion = expansion + failedEach;
				}
			}

	//		The middle items are always expanded by EACH

			for( idx = 1; idx < numItems - 1; idx ++ ) {

				detailDef = detailList.get( idx );
				detailContext = genEngine.getGenContextFactory().newGenContext( generatingBuild,
					genContext,
					detailDef.getGenDefName(),
					detailDef );
				detailContext.setPrevContext( genContext );

				itemRule = genEngine.findContextItem( detailContext, bodyEach );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedEach;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_EACH
						+ " \""
						+ bodyEach
						+ "\"" );
					expansion = expansion + failedEach;
				}
			}

	//		The last item is expanded by LAST or EACH

			detailDef = detailList.get( numItems - 1 );
			detailContext = genEngine.getGenContextFactory().newGenContext( generatingBuild,
				genContext,
				detailDef.getGenDefName(),
				detailDef );
			detailContext.setPrevContext( genContext );

			if( bodyLast != null ) {
				itemRule = genEngine.findContextItem( detailContext, bodyLast );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedLast;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_LAST
						+ " \""
						+ bodyLast
						+ "\"" );
					expansion = expansion + failedLast;
				}
			}
			else {
				itemRule = genEngine.findContextItem( detailContext, bodyEach );
				if( itemRule != null ) {
					itemExpansion = detailContext.expandItemBody( itemRule );
					if( itemExpansion != null ) {
						expansion = expansion + itemExpansion;
					}
					else {
						expansion = expansion + failedEach;
					}
				}
				else {
					genEngine.getLog().message( "Could not find expansion item for iterator \""
						+ iteratorName
						+ "\" "
						+ MssCFGelCompiler._ITERATOR_EACH
						+ " \""
						+ bodyEach
						+ "\"" );
					expansion = expansion + failedEach;
				}
			}
		}

	//	If an AFTER item is provided, we always expand it using the CURRENT
	//	context, not a sub-context.

		if( bodyAfter != null ) {
			if( itemAfter != null ) {
				itemExpansion = genContext.expandItemBody( itemAfter );
				if( itemExpansion != null ) {
					expansion = expansion + itemExpansion;
				}
				else {
					expansion = expansion + failedAfter;
				}
			}
			else {
				expansion = expansion + failedAfter;
			}
		}

	//	Return the cumulative results of the expansion

		return( expansion );
	}
}
