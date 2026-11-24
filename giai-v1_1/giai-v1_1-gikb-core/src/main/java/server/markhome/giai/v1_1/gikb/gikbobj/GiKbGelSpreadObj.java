// Description: Java 25 base object instance implementation for GelSpread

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

public class GiKbGelSpreadObj
	extends GiKbGelInstructionObj
	implements IGiKbGelSpreadObj
{

	public GiKbGelSpreadObj() {
		super();
	}

	public GiKbGelSpreadObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelSpreadTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSpread" );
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
		IGiKbGelSpreadObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().realiseGelSpread(
			(IGiKbGelSpreadObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().reallyDeepDisposeGelSpread( (IGiKbGelSpreadObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelSpreadObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().readGelSpreadByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelSpreadObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().readGelSpreadByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelSpreadTableObj getGelSpreadTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelSpread().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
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
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelSpread ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelSpreadRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public IGiKbGelSpread getGelSpreadRec() {
		return( (IGiKbGelSpread)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelSpreadObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelSpreadObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().lockGelSpread( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelSpreadEditObj getEditAsGelSpread() {
		return( (IGiKbGelSpreadEditObj)edit );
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
		return( getGelSpreadRec().getRequiredIteratorName() );
	}

	@Override
	public String getOptionalExpandBetween() {
		return( getGelSpreadRec().getOptionalExpandBetween() );
	}

	@Override
	public String getOptionalExpandBefore() {
		return( getGelSpreadRec().getOptionalExpandBefore() );
	}

	@Override
	public String getOptionalExpandFirst() {
		return( getGelSpreadRec().getOptionalExpandFirst() );
	}

	@Override
	public String getRequiredExpandEach() {
		return( getGelSpreadRec().getRequiredExpandEach() );
	}

	@Override
	public String getOptionalExpandLast() {
		return( getGelSpreadRec().getOptionalExpandLast() );
	}

	@Override
	public String getOptionalExpandLone() {
		return( getGelSpreadRec().getOptionalExpandLone() );
	}

	@Override
	public String getOptionalExpandEmpty() {
		return( getGelSpreadRec().getOptionalExpandEmpty() );
	}

	@Override
	public String getOptionalExpandAfter() {
		return( getGelSpreadRec().getOptionalExpandAfter() );
	}

	public String expand( MssCFGenContext genContext ) {
		String					itemExpansion = null;
		ICFLibAnyObj			detailDef = null;
		MssCFGenContext			detailContext = null;
		int						idx;
		int						numItems = 0;
		int						totalItems = 0;
		List<ICFLibAnyObj>		detailList;

		ICFGenKbGenItemObj		itemBetween = null;
		ICFGenKbGenItemObj		itemBefore = null;
		ICFGenKbGenItemObj		itemAfter = null;
		ICFGenKbGenItemObj		itemEmpty = null;

		ICFGenKbGenItemObj		itemRule = null;

		String					failedBetween = null;
		String					failedBefore = null;
		String					failedFirst = null;
		String					failedEach = null;
		String					failedLast = null;
		String					failedAfter = null;
		String					failedLone = null;
		String					failedEmpty = null;

		String					expansion = null;
		MssCFGenContext			subContext = null;

		final String S_ProcName = "CFGenKbGelSpreadObj.expand() ";

		String				iteratorName = getRequiredIteratorName();
		String				bodyBetween = getOptionalExpandBetween();
		String				bodyBefore = getOptionalExpandBefore();
		String				bodyFirst = getOptionalExpandFirst();
		String				bodyEach = getRequiredExpandEach();
		String				bodyLast = getOptionalExpandLast();
		String				bodyAfter = getOptionalExpandAfter();
		String				bodyLone = getOptionalExpandLone();
		String				bodyEmpty = getOptionalExpandEmpty();

		MssCFEngine genEngine = genContext.getGenEngine();

		ICFGenKbGenItemObj genItem = genEngine.findContextItem(genContext, iteratorName );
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

		subContext = genEngine.getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
			genContext,
			detailClassName,
			null );
		subContext.setPrevContext( genContext );

		if( bodyBetween != null ) {
			failedBetween = "$" + bodyBetween + "$";
			itemBetween = genEngine.findContextItem( genContext, bodyBetween );
			if( itemBetween == null ) {
				genEngine.getLog().message( "Could not find expansion item for iterator \""
					+ iteratorName
					+ "\" "
					+ MssCFGelCompiler._SPREAD_BETWEEN
					+ " \""
					+ bodyBetween
					+ "\"" );
			}
		}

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

		detailList = iterator.getDetailList( genContext );
		if( detailList == null ) {
			genEngine.getLog().message( "Could not get "
				+ iteratorName
				+ " detail object iteration.  \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

		expansion = "";

		totalItems = detailList.size();

		if( totalItems <= 0 ) {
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
		else {

			numItems = totalItems;
			while( numItems > 0 ) {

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

				if( numItems == 1 ) {

					detailDef = detailList.get(0);
					detailContext = genEngine.getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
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

					detailDef = detailList.get(0);
					detailContext = genEngine.getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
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

					for( idx = 1; idx < numItems - 1; idx ++ ) {

						detailDef = detailList.get( idx );
						detailContext = genEngine.getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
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

					detailDef = detailList.get( numItems - 1 );
					detailContext = genEngine.getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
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


				numItems --;

				if( numItems > 0 ) {
					if( bodyBetween != null ) {
						if( itemBetween != null ) {
							itemExpansion = genContext.expandItemBody( itemBetween );
							if( itemExpansion != null ) {
								expansion = expansion + itemExpansion;
							}
							else {
								expansion = expansion + failedBetween;
							}
						}
						else {
							expansion = expansion + failedBetween;
						}
					}
				}
			}
		}

		return( expansion );
	}
}
